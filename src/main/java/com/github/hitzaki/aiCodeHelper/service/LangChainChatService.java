package com.github.hitzaki.aiCodeHelper.service;

import com.github.hitzaki.aiCodeHelper.config.aiGuardrail.SafeInputGuardrail;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.guardrail.InputGuardrails;
import dev.langchain4j.service.spring.AiService;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * ai Service
 * @author hitzaki
 */
@InputGuardrails({ SafeInputGuardrail.class })
// @AiService
public interface LangChainChatService {
    @SystemMessage(fromResource = "system-prompt.txt")
    String chat(String message);

    @SystemMessage(fromResource = "system-prompt.txt")
    Report chatFormatReport(String message);

    record Report(String name, List<String> list, String info){}

    @SystemMessage(fromResource = "system-prompt.txt")
    Result<String> chatBySourceResult(String message);

    /**
     * 流式对话
     */
    @SystemMessage(fromResource = "system-prompt.txt")
    Flux<String> chatStream(@MemoryId int memoryId, @UserMessage String userMessage);

}
