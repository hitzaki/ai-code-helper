package com.github.hitzaki.aiCodeHelper;

import com.github.hitzaki.aiCodeHelper.service.AiChatService;
import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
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

    @Test
    void chat() {
        aiChatService.chatByText("你好，我是程序员hitzaki");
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
