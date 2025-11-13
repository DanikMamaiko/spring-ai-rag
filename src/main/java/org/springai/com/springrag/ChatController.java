package org.springai.com.springrag;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.QuestionAnswerAdvisor;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final OllamaChatModel ollamaChatModel; // Модель ИИ для генерации ответов
    private final VectorStore vectorStore;

    public ChatController(OllamaChatModel ollamaChatModel, VectorStore vectorStore) {
        this.ollamaChatModel = ollamaChatModel;
        this.vectorStore = vectorStore;
    }

    @PostMapping
    public String chat(@RequestBody String message) {
        return ChatClient.builder(ollamaChatModel)
                .build().prompt()
                // Добавление "советника" для поиска релевантной информации
                .advisors(new QuestionAnswerAdvisor(vectorStore))
                .user(message) // Пользовательский запрос
                .call() // Вызов цепочки обработки
                .content(); // Извлечение текстового ответа
    }
}
