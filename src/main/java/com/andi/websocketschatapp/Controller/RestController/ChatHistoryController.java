package com.andi.websocketschatapp.Controller.RestController;

import com.andi.websocketschatapp.Model.Message;
import com.andi.websocketschatapp.Model.dto.MessageDto;
import com.andi.websocketschatapp.Repository.MessageRepository;
import com.andi.websocketschatapp.Service.RoomService;
import lombok.Getter;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class ChatHistoryController
{
    private final RoomService roomService;
    private final MessageRepository messageRepository;

    public ChatHistoryController(RoomService roomService, MessageRepository messageRepository) {
        this.roomService = roomService;
        this.messageRepository = messageRepository;
    }

    @GetMapping("/{room}/messages")
    public ResponseEntity<List<MessageDto>> chatHistory(@PathVariable String room, Principal principal) {
        if (!roomService.canAccessRoom(room, principal.getName()))
        {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        List<MessageDto> top50Messages =
                messageRepository.findRecentByRoom(room, PageRequest.of(0, 50))
                        .stream()
                        .map(message ->
                                new MessageDto(message.getSender().getUsername(),message.getContent(),message.getCreatedAt()))
                        .toList();

        return ResponseEntity.ok(top50Messages);

    }
}
