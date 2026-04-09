package com.workshophub.dto;

import lombok.*;
import java.time.LocalDateTime;

public class RegistrationDtos {

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class RegistrationResponse {
        private String id;
        private String workshopId;
        private String userId;
        private String userName;
        private String userEmail;
        private LocalDateTime registeredAt;
        private String status;
    }
}
