package com.hui.springaillamademo.controller;

import com.hui.springaillamademo.dto.AiChatRequestDTO;
import com.hui.springaillamademo.dto.AiChatResponseDTO;
import com.hui.springaillamademo.service.AiChatService;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AiChatController {
    //注入Service
    private final AiChatService aiChatService;
    private final ChatClient chatClient;

    public AiChatController(AiChatService aiChatService, ChatClient.Builder chatClientBuilder){
        this.aiChatService = aiChatService;
        this.chatClient = chatClientBuilder.build();
    }

    /**
     * 规范版对话接口（支持GET/POST，参数更规范）
     */

    @GetMapping("/chat")
    public AiChatResponseDTO chat(@RequestParam String prompt){
        //封装请求DTO
        AiChatRequestDTO request = new AiChatRequestDTO();
        request.setPrompt(prompt);
        //调用Service，返回响应
        return aiChatService.chat(request);
    }

    // 新增：纯文本接口，浏览器直接看更直观
    @GetMapping("/chat/text")
    public String chatText(@RequestParam String prompt){
        return chatClient.prompt(prompt).call().content();
    }
}
