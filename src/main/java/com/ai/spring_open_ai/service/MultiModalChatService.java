package com.ai.spring_open_ai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service 
public class MultiModalChatService {

    private final ChatClient openAIChatClient;

	private final ChatClient ollamaChatClient;

    public MultiModalChatService(
        @Qualifier("openAIChatClient") ChatClient openAIChatClient, 
        @Qualifier("ollamaChatClient") ChatClient ollamaChatClient
    ) {

        this.openAIChatClient = openAIChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }      

   	public String chatWithOpenAILLM(String message) {
		System.out.println("chat with openAi");
		return this.openAIChatClient
				.prompt(message)
				.call()
				.content();
	}

	public String chatWithOllamaLLM(String message){
		System.out.println("chat with ollama");
		return this.ollamaChatClient
				.prompt(message)
				.call()
				.content();
	} 
}
