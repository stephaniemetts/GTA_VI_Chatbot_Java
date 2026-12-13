package com.chatbot;
import org.springframework.stereotype.Service;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.output.Response;



@Service
public class OllamaHelper {

    public float[] getVectorForQuestion(String prompt) {
        EmbeddingModel embeddingModel = OllamaEmbeddingModel.builder()
                .baseUrl("http://localhost:11434")        // Default local Ollama URL
                .modelName("nomic-embed-text")           // Your pulled embedding model
                .build();

        Response<Embedding> response = embeddingModel.embed(prompt);
        float[] vector = response.content().vector();
        System.out.println("Ollama Response:\n" + response);

        return vector;
    }

    public String getOllamaResponseAnswer(String prompt) {
        ChatLanguageModel model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434") // Default Ollama port
                .modelName("llama3")               // Specify your local model
                .temperature(0.7)
                .build();

        // 2. Execute a simple message call
        String response = model.generate(prompt);

        // 3. Print the output
        System.out.println("Ollama Response:\n" + response);
        return response;
    }
}
