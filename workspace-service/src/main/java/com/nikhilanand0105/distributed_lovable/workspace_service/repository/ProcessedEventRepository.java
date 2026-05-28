package com.nikhilanand0105.distributed_lovable.workspace_service.repository;

import com.nikhilanand0105.distributed_lovable.workspace_service.entity.ProcessedEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessedEventRepository extends JpaRepository<ProcessedEvent, String> {
}
