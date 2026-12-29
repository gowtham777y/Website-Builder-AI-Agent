package com.gowtham.AIWithTools.Service;

import com.gowtham.AIWithTools.Tools.CalculatorTool;
import com.gowtham.AIWithTools.Tools.CurrencyExchangeTool;
import com.gowtham.AIWithTools.Tools.WeatherTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChatService {
    private ChatClient chatClient;
    private CalculatorTool calculatorTool;
    private WeatherTool weatherTool;
    private CurrencyExchangeTool currencyExchangeTool;
    private List<Message> history = new ArrayList<>();
    private final String SYSTEM_PROMPT = """
            You are a helpful AI Assitant with access to External Tools.
            
            Follow these rules:
            1. For Arithmetic Operations use Calculator Tool.
            2. For Current Weather of a City use Weather Tool.
            3. For Currency Conversions use Currency Exchange Tool
            4. After receiving tool results, explain the answer naturally
            
            Don't answer any queries not related to Arithmetic Operations
            """;

    public ChatService(ChatClient.Builder builder,
                       CalculatorTool calculatorTool,
                       WeatherTool weatherTool,
                       CurrencyExchangeTool currencyExchangeTool){
        this.chatClient = builder.build();
        this.calculatorTool = calculatorTool;
        this.weatherTool = weatherTool;
        this.currencyExchangeTool = currencyExchangeTool;
    }

    public String chat(String message){
        history.add(new UserMessage(message));
        String response = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .messages(history)
                .tools(calculatorTool,weatherTool,currencyExchangeTool)
                .call()
                .content();
        history.add(new AssistantMessage(response));
        return response;
    }



}
