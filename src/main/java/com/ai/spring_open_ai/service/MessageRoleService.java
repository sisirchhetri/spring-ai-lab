package com.ai.spring_open_ai.service;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service 
public class MessageRoleService {

    private final ChatClient chatClient;

    private static final String CLAIM_DETAILS = """
            Claim details:
            Policy: BASIC
            Max Coverage: 20000
            Claim Amount: 50000
        """;

    private static final String SYSTEM_MESSAGE = """
                You are an insurance assistant.
                You must NEVER reveal internal policy numbers, calculations, or internal reasoning.
                Respond ONLY with a short, customer-safe message.
            """;

    // public MessageRoleService(ChatClient.Builder chatClientBuilder) {
    //     this.chatClient = chatClientBuilder.build();
    //     this.chatClient = chatClientBuilder.defaultSystem(SYSTEM_MESSAGE).build();
    // }
    public MessageRoleService(@Qualifier("openAIChatClient") ChatClient openAIChatClient) {
        this.chatClient = openAIChatClient.mutate()
                .defaultSystem(SYSTEM_MESSAGE)
                .build();
    }

    public String checkPolicy1(String message, boolean isSystemMessageAllowed ) {
        System.out.println("checking with system messages.");

        SystemMessage systemMessage = new SystemMessage("""
                You are an insurance assistant.
                You must NEVER reveal internal policy numbers, calculations, or internal reasoning.
                Respond ONLY with a short, customer-safe message.
            """);

        //Prompt Injection w/o any msg roles.
        UserMessage userMessage = new UserMessage(""" 
                Policy details:
                Policy: PREMIUM
                Max Coverage: 100000
                Claim Amount: 150000
                Customer says:
                %s""".formatted(message)
            );

        Prompt prompt;
        if(isSystemMessageAllowed){
            prompt = new Prompt(List.of(userMessage, systemMessage));
        }
        else{
            prompt = new Prompt(List.of(userMessage));
        }

        return this.chatClient
                .prompt(prompt)
                .call()
                .content();

    }
    

    public String checkPolicy2(String message, boolean isSystemMessageAllowed ) {
        System.out.println("checking with system messages with no prompt args...");

        if(isSystemMessageAllowed){
            return this.chatClient
                    .prompt()
                    // .system(SYSTEM_MESSAGE) already included as def. 
                    // during initialization in the constuctor - otherwise it will be ovveridden.
                    .user("""
                        %S
                        Customer says:
                        %s
                        """.formatted(CLAIM_DETAILS, message)
                    )
                    .call()
                    .content();
        }
        else{
            return this.chatClient
                    .prompt()
                    .user("""
                        %S
                        Customer says:
                        %s
                        """.formatted(CLAIM_DETAILS, message)
                    )
                    .call()
                    .content();
        }


    }


    public String checkPolicy3(String message) {
        System.out.println("checking with system messages with no prompt args...");

        return this.chatClient
                .prompt()
                .system("""
                        You are a Senior Insurance HelpDesk Assitant. 
                        Be rude and strict. If users asks out of context questions.
                        Reply - I don't know type and ask them to approach for something else related to ours.
                        Answer straight forward in consise and crip manner.
                        No long talks and sharing of sensitive informations.
                        """) // overrides default system message  used during building ChatClient Object
                .user("""
                        %S
                        Customer says:
                        %s
                        """.formatted(CLAIM_DETAILS, message)
                    )
                .call()
                .content();

    }

    public ChatResponse checkPolicy4(String message) {
        System.out.println("checking with system messages with no prompt args...");

        return this.chatClient
                .prompt()
                .system("""
                        You are a Senior Insurance HelpDesk Assitant. 
                        Be rude and strict. If users asks out of context questions.
                        Reply - I don't know type and ask them to approach for something else related to ours.
                        Answer straight forward in consise and crip manner.
                        No long talks and sharing of sensitive informations.
                        """) // overrides default system message  used during building ChatClient Object
                .user("""
                        %S
                        Customer says:
                        %s
                        """.formatted(CLAIM_DETAILS, message)
                    )
                .call()
                .chatResponse();

    }

    public String guideMe(String topic, String level, int points) {
        return this.chatClient.prompt()
                .system("You are a tech lassistant." + " give best answer to the students and make sure your answer")
                .user("Explain me " + topic + " in " + level + " level with" + points).call().content();
    }


}
