package com.lydon.ai.agent.rag.local;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.rag.Query;
import org.springframework.ai.rag.preretrieval.query.transformation.QueryTransformer;
import org.springframework.ai.rag.preretrieval.query.transformation.RewriteQueryTransformer;
import org.springframework.stereotype.Component;

/**
 * 查询重写和⁠翻译可以使查询更加‌精确和专业，但是要​注意保持查询的语义‎完整性。
 * 经过查询重写器后会变成，寻找28-35岁、身高170cm以上、本科及以上学历、职业稳定（如技术或管理）、情绪稳定、责任心强、有上进心、重视家庭、热爱旅行、具备良好沟通能力和健康消费观的未婚男士，希望双方能相互尊重、共同成长，建立温馨家庭。
 */
@Component
public class QueryRewriter {
    private final ChatClient.Builder chatClientBuilder;
    public QueryRewriter(ChatModel dashScopeChatModel){
        chatClientBuilder=ChatClient.builder(dashScopeChatModel);
    }
    public String doQueryRewrite(String query){
        Query q = new Query(query);
        QueryTransformer queryTransformer = RewriteQueryTransformer.builder()
                .chatClientBuilder(chatClientBuilder)
                .build();
        Query transformedQuery = queryTransformer.transform(q);
        return transformedQuery.text();
    }
}
