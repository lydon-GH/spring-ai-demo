package com.lydon.ai.agent.demo.invoke;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.dashscope.utils.ApiKey;

public class HttpApiInvoke {

    public static void main(String[] args) {
        // 设置请求URL
        String url = "https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation";

        // 构建请求体JSON数据
        JSONObject requestBody = JSONUtil.createObj()
                .set("model", "qwen-plus")
                .set("input", JSONUtil.createObj().set("messages", new JSONObject[]{
                        JSONUtil.createObj().set("role", "system").set("content", "You are a helpful assistant."),
                        JSONUtil.createObj().set("role", "user").set("content", "你是谁？")
                }))
                .set("parameters", JSONUtil.createObj().set("result_format", "message"));

        // 发起POST请求
        HttpResponse response = HttpRequest.post(url)
                .header("Authorization", "Bearer " + TestApiKey.apiKey)
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .execute();

        // 输出响应结果
        System.out.println(response.body());
    }
}
