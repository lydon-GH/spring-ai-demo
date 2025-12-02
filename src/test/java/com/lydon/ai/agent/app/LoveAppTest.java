package com.lydon.ai.agent.app;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class LoveAppTest {

    @Resource
    private LoveApp loveApp;
    @Test
    void testChat() {
        String chatId= UUID.randomUUID().toString();
        String message="你好，我是程序员鱼儿";
        String answer=loveApp.doChat(message, chatId);

        message="我想让我的另一半：玲儿 更爱我";
        answer=loveApp.doChat(message, chatId);
        Assertions.assertNotNull(answer);
        message="我的另一半叫什么来着？刚才跟你说过，帮我回忆一下";
        answer=loveApp.doChat(message, chatId);
        Assertions.assertNotNull(answer);


    }

    @Test
    void doChatWithReport() {
        String chatId= UUID.randomUUID().toString();
        String message="你好，我是程序员鱼儿,我想让我的另一半：玲儿 更爱我,但我不知道该怎么做";
        LoveApp.LoveReport report=loveApp.doChatWithReport(message, chatId);
        Assertions.assertNotNull(report);
    }

    @Test
    void doChatWithRag() {
        String chatId= UUID.randomUUID().toString();
//        String message="你好，我是程序员鱼儿,我已经结婚了，但是婚后关系不太亲密，怎么办";
        String message="我是一名22岁女生，普通本科毕业，目前工作稳定，167cm，身材正常，朋友们评价比较清纯，衣品不错，我希望寻找一位年龄在28至35岁之间、身高170厘米以上的男士。他应当拥有本科及以上学历，从事稳定的职业，例如专业技术或企业管理方向，具备责任心和上进心，能够共同规划未来\n" +
                "。在性格上，希望他情绪稳定、善良开朗，有良好的沟通能力，能相互尊重、理解与支持，遇到分歧时愿意坦诚交流，避免冷暴力\n" +
                "。期待我们的生活理念相近，重视家庭，能共同分担责任，一起经营温馨和谐的家庭氛围，并享受旅行、探索世界等共同爱好，创造美好回忆\n" +
                "。对于经济方面，看重对方的稳定收入和务实消费观，暂无婚史为佳" +
                "。最重要的是，双方能彼此信任、共同成长，在平凡日子里保持对生活的热情，携手面对未来";
        //经过查询重写器后会变成，寻找28-35岁、身高170cm以上、本科及以上学历、职业稳定（如技术或管理）、情绪稳定、责任心强、有上进心、重视家庭、热爱旅行、具备良好沟通能力和健康消费观的未婚男士，希望双方能相互尊重、共同成长，建立温馨家庭。
        String report=loveApp.doChatWithRag(message, chatId);
        Assertions.assertNotNull(report);
    }

    @Test
    void doChatWithRagCloud() {
        String chatId= UUID.randomUUID().toString();
        String message="你好，我是程序员鱼儿,我已经结婚了，但是婚后关系不太亲密，怎么办";
        String report=loveApp.doChatWithRagCloud(message, chatId);
        Assertions.assertNotNull(report);
    }

    @Test
    void doChatWithTools() {
        // 测试联网搜索问题的答案
        testMessage("周末想带女朋友去上海约会，推荐几个适合情侣的小众打卡地？");

        // 测试网页抓取：恋爱案例分析
        testMessage("最近和对象吵架了，看看编程导航网站（codefather.cn）的其他情侣是怎么解决矛盾的？");

        // 测试资源下载：图片下载
        testMessage("直接下载一张适合做手机壁纸的星空情侣图片为文件");

        // 测试终端操作：执行代码
        testMessage("执行 Python3 脚本来生成数据分析报告");

        // 测试文件操作：保存用户档案
        testMessage("保存我的恋爱档案为文件");

        // 测试 PDF 生成
        testMessage("生成一份‘七夕约会计划’PDF，包含餐厅预订、活动流程和礼物清单");
    }

    private void testMessage(String message) {
        String chatId = UUID.randomUUID().toString();
        String answer = loveApp.doChatWithTools(message, chatId);
        Assertions.assertNotNull(answer);
    }

    @Test
    void doChatWithMcp() {
        String chatId = UUID.randomUUID().toString();
//        String message="我的另一半住在广州琶洲附近，请帮我找到附近5公里以内的约会地点";
        String message="帮我搜索一些哄另一半开心的图片";
        String answer = loveApp.doChatWithMcp(message, chatId);
        Assertions.assertNotNull(answer);
    }
}