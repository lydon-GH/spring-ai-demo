package com.lydon.ai.agent.rag.local;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PgVectorVectorStoreConfigTest {
    @Resource
    VectorStore pgVectorStore;
    @Test
    void pgVectorStore() {
        List<Document> documents = List.of(
                new Document("鱼儿的编程导航有什么用？可以学编程，做项目啊", Map.of("meta1", "meta1")),
                new Document("程序员鱼儿的原创项目教程"),
                new Document("鱼儿这小伙子比较帅气", Map.of("meta2", "meta2")));
        // Add the documents to PGVector
        pgVectorStore.add(documents);
        // Retrieve documents similar to a query
        List<Document> results = this.pgVectorStore.similaritySearch(SearchRequest.builder().query("怎么学编程呀").topK(5).build());
        Assertions.assertNotNull(results);
    }
}