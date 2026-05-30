# Gen-AI
Gen-AI with Ollama, Spring-boot and React

#CheetahGPT 🐆
CheetahGPT is a blazing-fast, full-stack Generative AI chat application engineered to mimic the smooth, interactive experience of ChatGPT. It features a robust Spring Boot backend leveraging Ollama for local LLM orchestration, paired with a highly optimized React frontend that utilizes lazy loading and data streaming pipelines for real-time, fluid outputs.

# Key Features
Local AI Orchestration: Powered by Ollama, ensuring total data privacy and zero API costs by running LLMs completely locally.

Real-Time Data Streaming: Leverages reactive streams / Server-Sent Events (SSE) to push text tokens to the UI instantly as they are generated.

Lazy-Loaded React Architecture: Optimizes frontend performance using React.lazy() and Suspense, ensuring fast initial page loads and minimized bundle sizes.

Sleek UI/UX: A modern, clean, and intuitive chat interface designed for seamless, continuous conversation pipelines.

# Tech Stack
Backend
Java 21+

Spring Boot 3.x

Ollama (Supporting models like llama3, mistral, or phi3)

Frontend
React.js (Functional components & Hooks)

Vite (Next-generation frontend tooling)


# Prerequisites
Ensure you have the following installed locally before running the project:

Ollama

Java JDK 21 or higher

🛠️ Getting Started
1. Setup Ollama
Download Ollama and pull your preferred local model. CheetahGPT is configured to look for llama3 by default:

Bash
# Pull the model locally
ollama pull llama3

# Verify Ollama is running and responsive
ollama run llama3 "Hello Cheetah!"
2. Backend Setup (Spring Boot)
Navigate to your backend directory.

Ensure your application.properties or application.yml is configured to point to your local Ollama instance:

Properties
spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.options.model=llama3
Boot up the server:

Bash
./mvnw spring-boot:run
3. Frontend Setup (React)
Navigate to your React project root directory.

Install the necessary project dependencies:

Bash
npm install
Launch the development server:

Bash
npm run dev
💡 Architecture & Performance Optimization
The Streaming Pipeline
To prevent clunky text updates, the Spring Boot backend flushes token chunks directly into the HTTP response stream using reactive pipelines. The React frontend consumes this incoming stream chunk-by-chunk using the ReadableStream API, feeding it into the state instantly for a flawless "typewriter" effect.

Code-Splitting via Lazy Loading
Heavy terminal blocks, syntax highlighters, and sidebar history modules are strictly deferred using React lazy loading:
