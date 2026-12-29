package com.gowtham.AIWithTools.Tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CurrencyExchangeTool {
    private final RestClient restClient;

    public CurrencyExchangeTool(RestClient.Builder builder){
        this.restClient = builder.baseUrl("https://api.frankfurther.dev")
                .build();
    }

    @Tool(description = """
            Gets latest exchange rate between two currencies
            """)
    public String getExchangeRate(
            @ToolParam(description = "Source Currency code, for example USD")
            String from,
            @ToolParam(description = "Target Currency code, for example INR")
            String to
    ){
        return restClient.get()
                .uri("/v2/rate/{from}/{to}",from,to)
                .retrieve()
                .body(String.class);
    }

}
