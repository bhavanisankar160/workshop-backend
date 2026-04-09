package com.workshophub.dto;

import com.workshophub.entity.Workshop;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

public class WorkshopDtos {

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class WorkshopRequest {
        @NotBlank @Size(max = 200)
        private String title;
        @NotBlank
        private String description;
        @NotBlank @Size(max = 100)
        private String instructor;
        @NotBlank @Size(max = 100)
        private String category;
        @NotNull
        private Workshop.Level level;
        @NotBlank
        private String duration;
        @NotNull
        private ScheduleDto schedule;
        @NotNull @Min(1)
        private Integer maxParticipants;
        private Workshop.Status status;
        private String imageUrl;
    }

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class WorkshopResponse {
        private String id;
        private String title;
        private String description;
        private String instructor;
        private String category;
        private String level;
        private String duration;
        private ScheduleDto schedule;
        private Integer maxParticipants;
        private Integer currentParticipants;
        private String status;
        private String imageUrl;
        private List<MaterialDtos.MaterialResponse> materials;
        private LocalDateTime createdAt;
    }
}
