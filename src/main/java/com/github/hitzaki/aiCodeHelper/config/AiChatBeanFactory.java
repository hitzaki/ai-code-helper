package com.github.hitzaki.aiCodeHelper.config;

import com.github.hitzaki.aiCodeHelper.service.LangChainChatService;
import com.github.hitzaki.aiCodeHelper.tools.InterviewQuestionTool;
import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * TODO 
 * @author hitzaki
 */
@Configuration
public class AiChatBeanFactory {

    @Resource
    private ChatModel qwenChatModel;

    @Resource
    private ContentRetriever contentRetriever;

    @Resource
    private McpToolProvider mcpToolProvider;

    @Resource
    private StreamingChatModel qwenStreamingChatModel;

    @Bean
    public LangChainChatService langChainChatService(){
        // 会话记忆，最多20条
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(20);

        return AiServices
                .builder(LangChainChatService.class)
                .chatModel(qwenChatModel)
                .streamingChatModel(qwenStreamingChatModel)
                .chatMemory(chatMemory)
                .chatMemoryProvider(memoryId ->
                        MessageWindowChatMemory.withMaxMessages(10)) // 每个会话独立存储
                // .contentRetriever(contentRetriever)
                .tools(new InterviewQuestionTool()) // 工具调用
                .toolProvider(mcpToolProvider)
                .build();
    }
}
