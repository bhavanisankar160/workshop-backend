package com.workshophub.service;

import com.workshophub.dto.MaterialDtos.*;
import com.workshophub.entity.Material;
import com.workshophub.entity.Workshop;
import com.workshophub.exception.ResourceNotFoundException;
import com.workshophub.repository.MaterialRepository;
import com.workshophub.repository.WorkshopRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MaterialService {

    private final MaterialRepository materialRepository;
    private final WorkshopRepository workshopRepository;

    public List<MaterialResponse> getByWorkshop(Long workshopId) {
        return materialRepository.findByWorkshopId(workshopId)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public MaterialResponse addMaterial(Long workshopId, MaterialRequest request) {
        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new ResourceNotFoundException("Workshop", workshopId));

        Material material = Material.builder()
                .name(request.getName())
                .type(request.getType())
                .url(request.getUrl())
                .workshop(workshop)
                .build();

        return toResponse(materialRepository.save(material));
    }

    @Transactional
    public void deleteMaterial(Long materialId) {
        if (!materialRepository.existsById(materialId)) {
            throw new ResourceNotFoundException("Material", materialId);
        }
        materialRepository.deleteById(materialId);
    }

    private MaterialResponse toResponse(Material m) {
        return MaterialResponse.builder()
                .id(String.valueOf(m.getId()))
                .name(m.getName())
                .type(m.getType().name())
                .url(m.getUrl())
                .uploadedAt(m.getUploadedAt() != null ? m.getUploadedAt().toString() : null)
                .workshopId(String.valueOf(m.getWorkshop().getId()))
                .build();
    }
}
