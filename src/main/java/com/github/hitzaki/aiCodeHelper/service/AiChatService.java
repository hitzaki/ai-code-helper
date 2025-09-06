package com.github.hitzaki.aiCodeHelper.service;

import com.github.hitzaki.aiCodeHelper.constants.AiChatConstants;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 大模式交互
 * @author hitzaki
 */
@Slf4j
@Service
public class AiChatService {

    @Resource
    private ChatModel qwenChatModel;

    public String chatByText(String message){
        SystemMessage systemMessage = new SystemMessage(AiChatConstants.SYSTEM_MESSAGE);

        UserMessage userMessage = UserMessage.from(message);
        ChatResponse chatResponse = qwenChatModel.chat(systemMessage, userMessage);
        AiMessage aiMessage = chatResponse.aiMessage();
        log.info("AI PRINT: {}", aiMessage.toString());

        return aiMessage.text();
    }

    public String chatByUserMessage(UserMessage userMessage){
        ChatResponse chatResponse = qwenChatModel.chat(userMessage);
        AiMessage aiMessage = chatResponse.aiMessage();
        log.info("AI PRINT: {}", aiMessage.toString());

        return aiMessage.text();
    }

}
