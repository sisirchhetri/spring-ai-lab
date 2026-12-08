package com.ai.spring_open_ai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service 
public class OrderSupportAssistantService {

    private final ChatClient chatClient;

    @Value("classpath:prompts/order_system_template.st")
    private Resource systemResourceTemplate;

    @Value("classpath:prompts/order_user_template.st")
    private Resource userResourceTemplate;

    @Value("classpath:prompts/order_system_policy_template.st")
    private Resource systemPolicyResourceTemplate;



    public OrderSupportAssistantService(@Qualifier("openAIChatClient") ChatClient openAIChatClient) {
        this.chatClient = openAIChatClient;
    }


    /**
     * Call the LLM via Template Resource 
     * for our order suppost - Passing more Policy Related Knowledge to LLM 
     * for accurate response.
     * 
     * @param customerName
     * @param orderId
     * @param customerMessage
     * @return
     */
    public String assitWithOrderSupportTemplateResouceNPromptStuffing(String customerName, String orderId, String customerMessage){

        return chatClient
                    .prompt()
                    .system(systemPolicyResourceTemplate)
                    .user(promptUserSpec -> promptUserSpec.text(userResourceTemplate)
                        .param("customerName", customerName)
                        .param("orderId", orderId)
                        .param("customerMessage", customerMessage)
                    )
                    .call()
                    .content();
    }




    /**
     * Call the LLM via Template Resource 
     * for our order suppost
     * 
     * @param customerName
     * @param orderId
     * @param customerMessage
     * @return
     */
    public String assitWithOrderSupportTemplateResouce(String customerName, String orderId, String customerMessage){

        return chatClient
                    .prompt()
                    .system(systemResourceTemplate)
                    .user(promptUserSpec -> promptUserSpec.text(userResourceTemplate)
                        .param("customerName", customerName)
                        .param("orderId", orderId)
                        .param("customerMessage", customerMessage)
                    )
                    .call()
                    .content();
    }

    public String assitWithOrderSupport(String customerName, String orderId, String customerMessage){

        return chatClient
                .prompt()
                .system("""
                    You are a professional e-commerce customer support assistant.

                    Your goal is to write clear, empathetic, and solution oriented email
                    Never blame the customer or the company.

                    Keep the response concise and friendly.
                    Use the provided customer information and order details to generate an accurate respone.
                    """)
                .user(promptUserSpec -> promptUserSpec.text("""
                    A customer named {customerName} contacted support regarding Order ID {orderId}
                    
                    Customer Message:
                    "{customerMessage}"
                    Your task:
                        - Understand the customer's issue clearly.
                        - Apologize if there is any inconvenience.
                        - Provide a helpful next step or resolution.
                        - Maintain a professional and polite tone.
                        - Do NOT include subject line or signature.
                    """)
                    .param("customerName", customerName)
                    .param("orderId", orderId)
                    .param("customerMessage", customerMessage)
                )
                .call()
                .content();

    }

}
