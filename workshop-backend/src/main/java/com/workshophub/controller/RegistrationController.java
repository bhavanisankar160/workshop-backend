package com.workshophub.controller;

import com.workshophub.dto.ApiResponse;
import com.workshophub.dto.RegistrationDtos.RegistrationResponse;
import com.workshophub.entity.User;
import com.workshophub.service.AuthService;
import com.workshophub.service.RegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;
    private final AuthService authService;

    // POST /api/registrations/workshop/{workshopId}  — current user registers
    @PostMapping("/workshop/{workshopId}")
    public ResponseEntity<ApiResponse<RegistrationResponse>> register(
            @PathVariable Long workshopId,
            @AuthenticationPrincipal UserDetails userDetails) {
        User currentUser = authService.getCurrentUser(userDetails.getUsername());
        RegistrationResponse response = registrationService.register(workshopId, currentUser.getId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Registration successful"));
    }

    // DELETE /api/registrations/workshop/{workshopId}  — current user cancels
    @DeleteMapping("/workshop/{workshopId}")
    public ResponseEntity<ApiResponse<Void>> cancel(
            @PathVariable Long workshopId,
            @AuthenticationPrincipal UserDetails userDetails) {
        User currentUser = authService.getCurrentUser(userDetails.getUsername());
        registrationService.cancel(workshopId, currentUser.getId());
        return ResponseEntity.ok(ApiResponse.success("Registration cancelled"));
    }

    // GET /api/registrations/me  — current user's registrations
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<List<RegistrationResponse>>> getMyRegistrations(
            @AuthenticationPrincipal UserDetails userDetails) {
        User currentUser = authService.getCurrentUser(userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success(
                registrationService.getByUser(currentUser.getId()),
                "Registrations retrieved"));
    }

    // GET /api/registrations/workshop/{workshopId}  — all registrations for a workshop (ADMIN)
    @GetMapping("/workshop/{workshopId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<RegistrationResponse>>> getByWorkshop(
            @PathVariable Long workshopId) {
        return ResponseEntity.ok(ApiResponse.success(
                registrationService.getByWorkshop(workshopId),
                "Registrations retrieved"));
    }

    // GET /api/registrations  — all registrations (ADMIN)
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<RegistrationResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(
                registrationService.getAll(),
                "All registrations retrieved"));
    }
}
