package com.hui.springaillamademo.service.Impl;

import com.hui.springaillamademo.dto.AiChatRequestDTO;
import com.hui.springaillamademo.dto.AiChatResponseDTO;
import com.hui.springaillamademo.service.AiChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiChatServiceImpl implements AiChatService {

    //注入ChatClient
    private final ChatClient chatClient;

    public AiChatServiceImpl(ChatClient.Builder chatClientBuilder){
        this.chatClient = chatClientBuilder.build();
    }

    //封装AI模型调用逻辑
    @Override
    public AiChatResponseDTO chat(AiChatRequestDTO request) {
        //调用本地llama2模型
        String answer = chatClient.prompt(request.getPrompt()).call().content();
        //返回封装好的响应
        return new AiChatResponseDTO(answer);
    }
}
