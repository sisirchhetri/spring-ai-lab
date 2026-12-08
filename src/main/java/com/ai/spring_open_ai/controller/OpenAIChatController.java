package com.ai.spring_open_ai.controller;

import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ai.spring_open_ai.service.MessageRoleService;
import com.ai.spring_open_ai.service.OpenAIChatService;

@RestController
@RequestMapping("/openai/api")
public class OpenAIChatController {
	
	private final OpenAIChatService openAIChatService;
	private final MessageRoleService messageRoleService;

	public OpenAIChatController(OpenAIChatService openAIChatService, MessageRoleService messageRoleService) {
		this.openAIChatService = openAIChatService;
		this.messageRoleService = messageRoleService;
	}




	@GetMapping("/chat")
	public String chat(@RequestParam String message) {
		
		String response = openAIChatService.chatWithOpenAILLM(message);
		return response;
	}

	@GetMapping("/chatOllama")
	public String chatOllama(@RequestParam String message) {
		
		String response = openAIChatService.chatWithOllamaLLM(message);
		return response;
	}

	@GetMapping("/check-policy")
	public String checkPolicy(@RequestParam String message, @RequestParam boolean isSystemMessageAllowed) {
		
		// String response =  messageRoleService.checkPolicy1(message, isSystemMessageAllowed);
		// String response = messageRoleService.checkPolicy2(message, isSystemMessageAllowed);
		String response = messageRoleService.checkPolicy3(message);
		return response;
	}

	/**
	 * 
	 * @param message - User prompt
	 * @return ChatResponse Object 
	 */
	@GetMapping("/check-policy4")
	public ChatResponse checkPolicy4(@RequestParam String message) {
		return messageRoleService.checkPolicy4(message);
	}

	@GetMapping("/guideme")
	public String guideMe(@RequestParam String topic, @RequestParam String level, @RequestParam int points) {
		return messageRoleService.guideMe(topic, level, points);
	}
	


}
