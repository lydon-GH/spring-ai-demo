package com.lydon.ai.agent.tools;

import cn.hutool.Hutool;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IORuntimeException;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

/**
 * 读写文件的工具
 */
public class FileOperationTool {
    String FILE_SAVE_DIR = System.getProperty("user.dir") + FileUtil.FILE_SEPARATOR+"tmp";
    @Tool(description = "Read content from a file")
    public String readFile(@ToolParam(description = "name of file to read") String fileName){
        String filePath=FILE_SAVE_DIR+"/"+fileName;
        try {
            return FileUtil.readUtf8String(filePath);
        } catch (IORuntimeException e) {
            return "Error reading file :"+e.getMessage();
        }
    }

    @Tool(description = "write content to a file")
    public String writeFile(@ToolParam(description = "content to write to file") String content,@ToolParam(description = "name of file to write") String fileName){
        String filePath=FILE_SAVE_DIR+ FileUtil.FILE_SEPARATOR+fileName;
        try {
            FileUtil.mkdir(FILE_SAVE_DIR);
            FileUtil.writeUtf8String(content,filePath);
            return "File written successfully to: " + filePath;
        } catch (IORuntimeException e) {
            return "Error writing to file: " + e.getMessage();
        }
    }
}
