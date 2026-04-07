package com.hui.springaillamademo.dto;

import lombok.Data;

@Data
public class AiChatRequest {
    //用户提问内容
    private String prompt;
}
