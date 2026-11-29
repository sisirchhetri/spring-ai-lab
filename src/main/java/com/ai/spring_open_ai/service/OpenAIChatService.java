package com.ai.spring_open_ai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.ai.chat.client.DefaultChatClientBuilder;
//import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Service;

@Service
public class OpenAIChatService {

	// private final OpenAiChatModel openAiChatModel;

	// private final ChatClient chatClient;

	private final ChatClient openAIChatClient;

	private final ChatClient ollamaChatClient;

	public OpenAIChatService(
			@Qualifier("openAIChatClient") ChatClient openAIChatClient,
			@Qualifier("ollamaChatClient") ChatClient ollamaChatClient) {

		this.openAIChatClient = openAIChatClient;
		this.ollamaChatClient = ollamaChatClient;
	}

	// public OpenAIChatService(ChatClient.Builder builder) {
	// this.chatClient = builder.build();
	// }

	// public OpenAIChatService(DefaultChatClientBuilder builder) {
	// this.chatClient = builder.build();
	// }

	public String chatWithOpenAILLM(String message) {
		System.out.println("chat with openAi");
		return this.openAIChatClient
		// all types of message roles (Prompt)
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
