package com.lydon.ai.agent.rag;

import com.lydon.ai.agent.rag.local.LoveAppDocumentLoader;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LoveAppDocumentLoaderTest {
    @Resource
    LoveAppDocumentLoader loveAppDocumentLoader;

    @Test
    void loadMarkDownDocuments() {
        loveAppDocumentLoader.loadMarkDownDocuments();
    }
}