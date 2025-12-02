package com.lydon.ai.agent.tools;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FileOperationToolTest {
    String fileName="测试文件.txt";

    @Test
    void readFile() {
        FileOperationTool fileOperationTool = new FileOperationTool();
        String content=fileOperationTool.readFile(fileName);
        Assertions.assertNotNull(content);
        System.out.println(content);
    }

    @Test
    void writeFile() {
        FileOperationTool fileOperationTool = new FileOperationTool();
        String content="测试写入文件的内容";
        String result=fileOperationTool.writeFile(content,fileName);
        Assertions.assertNotNull(result);
        System.out.println(result);
    }
}