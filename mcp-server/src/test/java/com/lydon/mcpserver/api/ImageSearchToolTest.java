package com.lydon.mcpserver.api;

import com.lydon.mcpserver.api.ImageSearchTool;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ImageSearchToolTest {

    @Resource
    ImageSearchTool imageSearchTool;
    @Test
    void searchImage() {
        String result=imageSearchTool.searchImage("computer");
        Assertions.assertNotNull(result);
        System.out.println(result);
    }
}