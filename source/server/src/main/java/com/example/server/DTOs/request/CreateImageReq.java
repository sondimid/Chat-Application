package com.example.server.DTOs.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
@Builder
public class CreateImageReq {
    @NotNull
    private MultipartFile file;
    @NotBlank
    private String folder;
}
