package com.lydon.ai.agent.demo.invoke;

import dev.langchain4j.community.model.dashscope.QwenChatModel;

public class LangchainInvoke {
    public static void main(String[] args) {
        QwenChatModel qwenChatModel =QwenChatModel.builder().apiKey(TestApiKey.apiKey).modelName("qwen-max").build();
        String text=qwenChatModel.chat("我是鱼儿");
        System.out.println(text);
    }
}
