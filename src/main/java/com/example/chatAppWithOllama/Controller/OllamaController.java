package com.example.chatAppWithOllama.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.util.Map;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@RestController
@RequestMapping("/api/ollama")
@CrossOrigin(origins = "http://localhost:3000")
public class OllamaController {

    @PostMapping(value = "/chat", produces = "application/json")
    public ResponseEntity<StreamingResponseBody> chatWithOllama(@RequestBody Map<String, String> request) {
        String prompt = request.get("prompt");
        return ResponseEntity.ok(outputStream -> {
            try {
                HttpClient client = HttpClient.newHttpClient();
                String json = String.format("{\"model\": \"tinyllama\", \"prompt\": \"%s\"}", prompt);
                HttpRequest ollamaRequest = HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:11434/api/generate"))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(json))
                        .build();

                client.send(ollamaRequest, HttpResponse.BodyHandlers.ofLines())
                        .body()
                        .forEach(line -> {
                            try {
                                outputStream.write((line + "\n").getBytes());
                                outputStream.flush();
                            } catch (Exception ignored) {}
                        });
            } catch (Exception e) {
                outputStream.write(("Error: " + e.getMessage()).getBytes());
            }
        });
    }
}
