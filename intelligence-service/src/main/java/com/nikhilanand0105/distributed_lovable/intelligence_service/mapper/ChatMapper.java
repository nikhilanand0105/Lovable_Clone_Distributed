package com.nikhilanand0105.distributed_lovable.intelligence_service.mapper;

import com.nikhilanand0105.distributed_lovable.intelligence_service.dto.chat.ChatResponse;
import com.nikhilanand0105.distributed_lovable.intelligence_service.entity.ChatMessage;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChatMapper {

    List<ChatResponse> fromListOfChatMessage(List<ChatMessage> chatMessageList);
}
