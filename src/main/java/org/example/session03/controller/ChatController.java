package org.example.session03.controller;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/ai/stream")
public class ChatController {
    private final ChatModel chatModel;

    public ChatController(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @GetMapping(
            produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamAIResponse(
            @RequestParam String prompt,
            @RequestParam(defaultValue = "0.3")
            Double temp) {
        OpenAiChatOptions options = OpenAiChatOptions.builder()
                .temperature(temp)
                .maxTokens(500)
                .build();
        Prompt p = new Prompt(prompt, options);
        return chatModel.stream(p)
                .map(r -> Optional.ofNullable(r.getResult())
                        .map(x -> x.getOutput().getText())
                        .orElse(""));
    }

}
