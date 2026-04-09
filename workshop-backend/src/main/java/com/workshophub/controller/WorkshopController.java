package com.workshophub.controller;

import com.workshophub.dto.ApiResponse;
import com.workshophub.dto.WorkshopDtos.*;
import com.workshophub.service.WorkshopService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workshops")
@RequiredArgsConstructor
public class WorkshopController {

    private final WorkshopService workshopService;

    // GET /api/workshops?search=&category=&level=&status=
    @GetMapping
    public ResponseEntity<ApiResponse<List<WorkshopResponse>>> getAllWorkshops(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String level,
            @RequestParam(required = false) String status) {
        return ResponseEntity.ok(ApiResponse.success(
                workshopService.getAllWorkshops(search, category, level, status),
                "Workshops retrieved successfully"));
    }

    // GET /api/workshops/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<WorkshopResponse>> getWorkshop(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(
                workshopService.getWorkshopById(id),
                "Workshop retrieved successfully"));
    }

    // POST /api/workshops  (ADMIN only)
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<WorkshopResponse>> createWorkshop(
            @Valid @RequestBody WorkshopRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(workshopService.createWorkshop(request), "Workshop created"));
    }

    // PUT /api/workshops/{id}  (ADMIN only)
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<WorkshopResponse>> updateWorkshop(
            @PathVariable Long id,
            @Valid @RequestBody WorkshopRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
                workshopService.updateWorkshop(id, request), "Workshop updated"));
    }

    // DELETE /api/workshops/{id}  (ADMIN only)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteWorkshop(@PathVariable Long id) {
        workshopService.deleteWorkshop(id);
        return ResponseEntity.ok(ApiResponse.success("Workshop deleted"));
    }
}
