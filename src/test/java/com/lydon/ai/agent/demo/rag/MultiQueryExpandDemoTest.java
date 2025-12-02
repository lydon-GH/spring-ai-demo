package com.lydon.ai.agent.demo.rag;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.ai.rag.Query;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MultiQueryExpandDemoTest {
    @Resource
    MultiQueryExpandDemo multiQueryExpandDemo;
    @Test
    void expand() {
        List<Query> querys=multiQueryExpandDemo.expand("程序员鱼皮是谁呀呀？");
        Assertions.assertNotNull(querys);
    }
}