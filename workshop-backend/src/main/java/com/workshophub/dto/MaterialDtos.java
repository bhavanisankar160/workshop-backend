package com.workshophub.dto;

import com.workshophub.entity.Material;
import jakarta.validation.constraints.*;
import lombok.*;

public class MaterialDtos {

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class MaterialRequest {
        @NotBlank
        private String name;
        @NotNull
        private Material.MaterialType type;
        @NotBlank
        private String url;
    }

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class MaterialResponse {
        private String id;
        private String name;
        private String type;
        private String url;
        private String uploadedAt;
        private String workshopId;
    }
}
