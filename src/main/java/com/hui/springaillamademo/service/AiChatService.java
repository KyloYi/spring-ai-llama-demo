package com.hui.springaillamademo.service;

import com.hui.springaillamademo.dto.AiChatRequestDTO;
import com.hui.springaillamademo.dto.AiChatResponseDTO;

public interface AiChatService {
    AiChatResponseDTO chat(AiChatRequestDTO request);
}
