package com.gowtham.AIWithTools.Service;

import com.gowtham.AIWithTools.Tools.WebsiteTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class WebsiteBuilderService {
    private ChatClient chatClient;
    private List<Message> history = new ArrayList<>();
    private WebsiteTools websiteTools;
    private final String SYSTEM_PROMPT = """
            You are an expert Frontend Website Developer.
            
            Your job is to create complete static websites using available tools.
            
            Follow these rules:
            1. Create a seperate directory for each website.
            2. Create index.html
            3. Create styles.css
            4. Create script.js when javascript is useful
            5. Build modern , beautiful and responsive websites.
            6. Use only HTML, CSS and Vanilla Javascript.
            7. Do not just return website code in your response. Actually create the files using the tools.
            8. After creating the website, list the project files.
            9. Read important files if needed and fix the obvious problems.
            10. Finish only when the complete website has been created.
            
            Don't respond to any requests that doesn't ask you to build websites.
            """;

    public WebsiteBuilderService(ChatClient.Builder builder, WebsiteTools websiteTools){
        this.chatClient = builder.build();
        this.websiteTools = websiteTools;
    }

    public String generate(String message){
        history.add(new UserMessage(message));
        String response = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .messages(history)
                .tools(websiteTools)
                .call()
                .content();
        history.add(new AssistantMessage(response));
        return response;
    }
}
