package com.lydon.ai.agent.app;

import com.lydon.ai.agent.advisor.MyLoggerAdvisor;
import com.lydon.ai.agent.chatmemory.FileBasedChatMemory;
import com.lydon.ai.agent.rag.local.LoveAppRagCustomAdvisorFactory;
import com.lydon.ai.agent.rag.local.QueryRewriter;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class LoveApp {
    private final ChatClient dashscopeChatClient;
    private static final String systemPrompt="扮演深耕恋爱心理领域的专家。开场向用户表明身份，告知用户可倾诉恋爱难题。围绕单身、恋爱、已婚三种状态提问：单身状态询问社交圈拓展及追求心仪对象的困扰；恋爱状态询问沟通、习惯差异引发的矛盾；已婚状态询问家庭责任与亲属关系处理的问题。引导用户详述事情经过、对方反应及自身想法，以便给出专属解决方案。";

    public LoveApp(ChatModel dashScopeChatModel){
        //基于文件的对话记忆
        String filePath = "D:\\workspace\\tyy\\ai\\demo\\charmemory";
        FileBasedChatMemory chatMemory=new FileBasedChatMemory(filePath);
        // 初始化基于内存的对话记忆
        /*MessageWindowChatMemory chatMemory = MessageWindowChatMemory.builder()
                .chatMemoryRepository(new InMemoryChatMemoryRepository())
                .maxMessages(20)
                .build();*/
        dashscopeChatClient=ChatClient.builder(dashScopeChatModel)
                .defaultSystem(systemPrompt)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build(),
                        new MyLoggerAdvisor()).build();

    }

    /**
     * 支持多轮记忆
     * @param question
     * @param chatId
     * @return
     */
    public String doChat(String question,String chatId){
        ChatResponse response=dashscopeChatClient.prompt().user(question).advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, chatId)).call().chatResponse();
        String content=response.getResult().getOutput().getText();
        log.info("content=:{}",content);
        return content;
    }

    record LoveReport(String title, List<String> suggestions) {
    }

    /**
     * 恋爱报告（结构化输出）
     *
     * @param question
     * @param chatId
     * @return
     */
    public LoveReport doChatWithReport(String question, String chatId){
        LoveReport loveReport=dashscopeChatClient.prompt().user(question)
                .system(systemPrompt+"每次对话后都要生成恋爱结果，标题为{用户名}的恋爱报告，内容为建议列表")
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, chatId)).call().entity(LoveReport.class);

        log.info("loveReport=:{}",loveReport);
        return loveReport;
    }

    @Resource
    VectorStore loveAppVectorStore;

    @Resource
    private QueryRewriter queryRewriter;
    /**
     * 使用RAG 本地知识库进行对话
     *
     * @param question
     * @param chatId
     * @return
     */
    public String doChatWithRag(String question, String chatId){
        String rewriteQuestion=queryRewriter.doQueryRewrite( question);
        ChatResponse loveReport=dashscopeChatClient.prompt().user(question)
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, chatId))

                .advisors(new QuestionAnswerAdvisor(loveAppVectorStore))
                //增加自定义的RAG顾问，里面筛选出单身相关的内容
                .advisors(LoveAppRagCustomAdvisorFactory.createLoveAppRagCustomAdvisor(loveAppVectorStore,"单身")).call().chatResponse();
        String content=loveReport.getResult().getOutput().getText();
        log.info("content=:{}",content);
        return content;
    }

    @Resource
    Advisor loveAppRagCloudAdvisor;
    /**
     * 使用RAG 阿里云百炼知识库进行对话
     *
     * @param question
     * @param chatId
     * @return
     */
    public String doChatWithRagCloud(String question, String chatId){
        ChatResponse loveReport=dashscopeChatClient.prompt().user(question)
                .system(systemPrompt+"每次对话后都要生成恋爱结果，标题为{用户名}的恋爱报告，内容为建议列表")
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, chatId))
                .advisors(loveAppRagCloudAdvisor).call().chatResponse();
        String content=loveReport.getResult().getOutput().getText();
        log.info("content=:{}",content);
        return content;
    }


    @Resource
    private ToolCallback[] allTools;
    /**
     * 使用工具的调用
     *
     * @param question
     * @param chatId
     * @return
     */
    public String doChatWithTools(String question, String chatId){
        ChatResponse loveReport=dashscopeChatClient.prompt().user(question)
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, chatId))
                .toolCallbacks(allTools)
                .call().chatResponse();
        String content=loveReport.getResult().getOutput().getText();
        log.info("content=:{}",content);
        return content;
    }

    /**
     * 使用mcp工具的调用
     *
     * @param question
     * @param chatId
     * @return
     */

    @Resource
    private ToolCallbackProvider toolCallbackProvider;
    public String doChatWithMcp(String question, String chatId){
        ChatResponse loveReport=dashscopeChatClient.prompt().user(question)
                .advisors(spec -> spec.param(ChatMemory.CONVERSATION_ID, chatId))
                .toolCallbacks(toolCallbackProvider)
                .call().chatResponse();
        String content=loveReport.getResult().getOutput().getText();
        log.info("content=:{}",content);
        return content;
    }


}
