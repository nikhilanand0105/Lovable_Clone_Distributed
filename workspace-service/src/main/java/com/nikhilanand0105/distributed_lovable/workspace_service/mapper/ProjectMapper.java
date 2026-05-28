package com.nikhilanand0105.distributed_lovable.workspace_service.mapper;

import com.nikhilanand0105.distributed_lovable.common_lib.enums.ProjectRole;
import com.nikhilanand0105.distributed_lovable.workspace_service.dto.project.ProjectResponse;
import com.nikhilanand0105.distributed_lovable.workspace_service.dto.project.ProjectSummaryResponse;
import com.nikhilanand0105.distributed_lovable.workspace_service.entity.Project;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toProjectResponse(Project project);

    ProjectSummaryResponse toProjectSummaryResponse(Project project, ProjectRole role);

    List<ProjectSummaryResponse> toListOfProjectSummaryResponse(List<Project> projects);

}
