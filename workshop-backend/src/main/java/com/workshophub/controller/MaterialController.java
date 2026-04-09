package com.workshophub.controller;

import com.workshophub.dto.ApiResponse;
import com.workshophub.dto.MaterialDtos.*;
import com.workshophub.service.MaterialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materials")
@RequiredArgsConstructor
public class MaterialController {

    private final MaterialService materialService;

    // GET /api/materials/workshop/{workshopId}
    @GetMapping("/workshop/{workshopId}")
    public ResponseEntity<ApiResponse<List<MaterialResponse>>> getByWorkshop(
            @PathVariable Long workshopId) {
        return ResponseEntity.ok(ApiResponse.success(
                materialService.getByWorkshop(workshopId),
                "Materials retrieved"));
    }

    // POST /api/materials/workshop/{workshopId}  (ADMIN only)
    @PostMapping("/workshop/{workshopId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<MaterialResponse>> addMaterial(
            @PathVariable Long workshopId,
            @Valid @RequestBody MaterialRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        materialService.addMaterial(workshopId, request),
                        "Material added"));
    }

    // DELETE /api/materials/{materialId}  (ADMIN only)
    @DeleteMapping("/{materialId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteMaterial(@PathVariable Long materialId) {
        materialService.deleteMaterial(materialId);
        return ResponseEntity.ok(ApiResponse.success("Material deleted"));
    }
}
