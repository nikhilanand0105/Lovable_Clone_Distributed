package com.nikhilanand0105.distributed_lovable.workspace_service.dto.project;


import com.nikhilanand0105.distributed_lovable.common_lib.enums.ProjectRole;

import java.time.Instant;

public record ProjectSummaryResponse(
        Long id,
        String name,
        Instant createdAt,
        Instant updatedAt,
        ProjectRole role
) {
}
