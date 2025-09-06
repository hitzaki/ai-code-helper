package com.github.hitzaki.aiCodeHelper;

import com.github.hitzaki.aiCodeHelper.service.AiChatService;
import com.github.hitzaki.aiCodeHelper.service.LangChainChatService;
import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.service.Result;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * test
 * @author hitzaki
 */
@SpringBootTest
public class AiCodeTests {

    @Resource
    private AiChatService aiChatService;

    @Resource
    private LangChainChatService langChainChatService;

    @Test
    void chat() {
        String chat = langChainChatService.chat("你好，我是程序员hitzaki");
        System.out.println(chat);
        // aiChatService.chatByText("你好，我是程序员hitzaki");
    }

    @Test
    void chatFormatReport() {
        LangChainChatService.Report report = langChainChatService.chatFormatReport("你好，我是程序员hitzaki, 给我一些学习上的建议");
        System.out.println(report);
    }

    @Test
    void chatBySourceResult() {
        Result<String> stringResult = langChainChatService.chatBySourceResult("你好，我是程序员hitzaki, 学编程两年了，请帮我制定学习报告");
        System.out.println(stringResult.sources());
        System.out.println(stringResult.content());
    }

    @Test
    void chatByTools() {
        Result<String> stringResult = langChainChatService.chatBySourceResult("有哪些常见的计算机网络面试题");
        System.out.println(stringResult.sources());
        System.out.println(stringResult.content());
    }

    @Test
    void chatByMcpTools() {
        Result<String> stringResult = langChainChatService.chatBySourceResult("什么是程序员鱼皮的编程导航？");
        System.out.println(stringResult.sources());
        System.out.println(stringResult.content());
    }

    @Test
    void chatMultiMode() {
        UserMessage userMessage = UserMessage.from(
                TextContent.from("描述图片"),
                ImageContent.from("https://www.codefather.cn/logo.png")
        );
         aiChatService.chatByUserMessage(userMessage);
    }

}
