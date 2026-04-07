package com.asds.story;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.model.chat.ChatLanguageModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OpenAiClient {

    private final ChatLanguageModel chatLanguageModel;

    public String chat(List<ChatMessage> messages) {
        return chatLanguageModel.chat(messages).aiMessage().text();
    }
}
