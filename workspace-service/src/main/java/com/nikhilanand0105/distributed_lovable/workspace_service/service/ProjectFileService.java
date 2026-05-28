package com.nikhilanand0105.distributed_lovable.workspace_service.service;


import com.nikhilanand0105.distributed_lovable.common_lib.dto.FileTreeDto;
import com.nikhilanand0105.distributed_lovable.workspace_service.dto.project.FileContentResponse;

public interface ProjectFileService {
    FileTreeDto getFileTree(Long projectId);

    String getFileContent(Long projectId, String path);

    void saveFile(Long projectId, String filePath, String fileContent);
}
