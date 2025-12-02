package com.lydon.ai.agent.demo.invoke;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.boot.CommandLineRunner;

//@Component
public class SpringAiInvoke implements CommandLineRunner {
    @Resource
    ChatModel dashscopeChatModel;

    @Override
    public void run(String... args) throws Exception {
        AssistantMessage message=dashscopeChatModel.call(new Prompt("您好，我是鱼儿")).getResult().getOutput();
        System.out.println(message.getText());
    }
}
