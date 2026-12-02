package com.andi.websocketschatapp.Model.dto;

import java.time.LocalDateTime;

public record MessageDto(String sender,String content, LocalDateTime createdAt) {
}
