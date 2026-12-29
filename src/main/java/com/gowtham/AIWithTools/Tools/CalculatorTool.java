package com.gowtham.AIWithTools.Tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class CalculatorTool {
    @Tool(description = """
            Performs Arithmetic Operations
            Allowed Methods are: Add, Subtract, Divide, Multiply, mod and Power
            """)
    public double calculate(
            @ToolParam(description = "First Number")
            double a,
            @ToolParam(description = "Second Number")
            double b,
            @ToolParam(description = "Operation: Add, Subtract, Multiply, Divide, Mod, Power")
            String operation
    ){
        System.out.println("Calculator Tool Called");
        System.out.println("a:"+a+" b:"+b+" operation:"+operation);
        if (operation.equals("add")){
            return a+b;
        } else if(operation.equals("subtract")){
            return a-b;
        } else if(operation.equals("multiply")){
            return a*b;
        } else if(operation.equals("divide")){
            if (b==0){
                throw new IllegalArgumentException("Cannot divide by 0");
            }
            return a/b;
        } else if(operation.equals("power")){
            return Math.pow(a,b);
        } else{
            if (b==0){
                throw new IllegalArgumentException("Cannot mod by 0");
            }
            return a%b;
        }
    }
}
