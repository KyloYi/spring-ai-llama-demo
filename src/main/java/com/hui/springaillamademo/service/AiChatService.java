package com.hui.springaillamademo.service;

import com.hui.springaillamademo.dto.AiChatRequest;
import com.hui.springaillamademo.dto.AiChatResponse;

public interface AiChatService {
    AiChatResponse chat(AiChatRequest request);
}
