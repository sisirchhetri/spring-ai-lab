package com.ai.spring_open_ai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class ChatConfig {


    // Defining/Include System Message in Configuration/Bean Creation
    // @Bean
    // ChatClient chatClient(ChatClient.Builder chatBuilder){
    //     return chatBuilder.defaultSystem("SYSTEM_MESSAGE").build();
    // }

    @Bean
    ChatClient openAIChatClient(OpenAiChatModel openAiChatModel){
        return ChatClient.builder(openAiChatModel).build();
    }

    @Bean
    ChatClient ollamaChatClient(OllamaChatModel ollamaChatModel){
        return ChatClient.builder(ollamaChatModel).build();
    }
}
