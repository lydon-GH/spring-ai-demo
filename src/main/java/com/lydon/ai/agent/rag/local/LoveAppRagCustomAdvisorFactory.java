package com.lydon.ai.agent.rag.local;

import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.retrieval.search.DocumentRetriever;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.ai.vectorstore.filter.FilterExpressionBuilder;

/**
 * 自定义的RAG检索增强顾问的工厂
 */
public class LoveAppRagCustomAdvisorFactory {
    public static Advisor createLoveAppRagCustomAdvisor(VectorStore vectorStore,String status){
        Filter.Expression expression=new FilterExpressionBuilder().eq("status",status).build();
        DocumentRetriever documentRetriever= VectorStoreDocumentRetriever.builder()
                .vectorStore(vectorStore).filterExpression(expression).similarityThreshold(0.5).topK(3).build();
        return RetrievalAugmentationAdvisor.builder()
                //空查询时的提示语
                .queryAugmenter(LoveAppContextualQueryAugmenterFactory.createInstance())
                .documentRetriever(documentRetriever).build();
    }
}
