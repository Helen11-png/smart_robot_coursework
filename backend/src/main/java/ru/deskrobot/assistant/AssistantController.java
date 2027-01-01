package ru.deskrobot.assistant;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
class AssistantController {

    private final ChatClient chat;

    AssistantController(ChatClient.Builder builder) {
        this.chat = builder
                .defaultSystem("Ты настольный робот-помощник. Отвечай по-русски, коротко.")
                .build();
    }

    @PostMapping(value = "/ask", produces = "text/plain;charset=UTF-8")
    String ask(@RequestBody String question) {
        return chat.prompt().user(question).call().content();
    }
}