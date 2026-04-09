package com.workshophub.controller;

import com.workshophub.dto.ApiResponse;
import com.workshophub.entity.Registration;
import com.workshophub.entity.Workshop;
import com.workshophub.repository.RegistrationRepository;
import com.workshophub.repository.UserRepository;
import com.workshophub.repository.WorkshopRepository;
import lombok.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final WorkshopRepository workshopRepository;
    private final RegistrationRepository registrationRepository;
    private final UserRepository userRepository;

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<DashboardStats>> getStats() {
        DashboardStats stats = DashboardStats.builder()
                .totalWorkshops(workshopRepository.count())
                .upcomingWorkshops(workshopRepository.countByStatus(Workshop.Status.upcoming))
                .ongoingWorkshops(workshopRepository.countByStatus(Workshop.Status.ongoing))
                .completedWorkshops(workshopRepository.countByStatus(Workshop.Status.completed))
                .totalRegistrations(registrationRepository.count())
                .confirmedRegistrations(registrationRepository.countByStatus(Registration.RegistrationStatus.confirmed))
                .waitlistRegistrations(registrationRepository.countByStatus(Registration.RegistrationStatus.waitlist))
                .totalUsers(userRepository.count())
                .build();
        return ResponseEntity.ok(ApiResponse.success(stats, "Stats retrieved"));
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DashboardStats {
        private long totalWorkshops;
        private long upcomingWorkshops;
        private long ongoingWorkshops;
        private long completedWorkshops;
        private long totalRegistrations;
        private long confirmedRegistrations;
        private long waitlistRegistrations;
        private long totalUsers;
    }
}
