package com.workshophub.service;

import com.workshophub.dto.MaterialDtos.MaterialResponse;
import com.workshophub.dto.ScheduleDto;
import com.workshophub.dto.WorkshopDtos.*;
import com.workshophub.entity.Workshop;
import com.workshophub.exception.BadRequestException;
import com.workshophub.exception.ResourceNotFoundException;
import com.workshophub.repository.WorkshopRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkshopService {

    private final WorkshopRepository workshopRepository;

    public List<WorkshopResponse> getAllWorkshops(String search, String category,
                                                   String level, String status) {
        Workshop.Level levelEnum = null;
        Workshop.Status statusEnum = null;

        try { if (level != null && !level.isBlank()) levelEnum = Workshop.Level.valueOf(level); }
        catch (IllegalArgumentException ignored) {}
        try { if (status != null && !status.isBlank()) statusEnum = Workshop.Status.valueOf(status); }
        catch (IllegalArgumentException ignored) {}

        String searchParam = (search != null && !search.isBlank()) ? search : null;
        String categoryParam = (category != null && !category.isBlank()) ? category : null;

        return workshopRepository.findWithFilters(searchParam, categoryParam, levelEnum, statusEnum)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public WorkshopResponse getWorkshopById(Long id) {
        Workshop workshop = workshopRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workshop", id));
        return toResponse(workshop);
    }

    @Transactional
    public WorkshopResponse createWorkshop(WorkshopRequest request) {
        Workshop workshop = Workshop.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .instructor(request.getInstructor())
                .category(request.getCategory())
                .level(request.getLevel())
                .duration(request.getDuration())
                .scheduleDate(LocalDate.parse(request.getSchedule().getDate()))
                .scheduleTime(LocalTime.parse(request.getSchedule().getTime()))
                .maxParticipants(request.getMaxParticipants())
                .currentParticipants(0)
                .status(request.getStatus() != null ? request.getStatus() : Workshop.Status.upcoming)
                .imageUrl(request.getImageUrl() != null ? request.getImageUrl()
                        : "https://images.unsplash.com/photo-1591115765373-5207764f72e7?w=800&h=400&fit=crop")
                .build();

        return toResponse(workshopRepository.save(workshop));
    }

    @Transactional
    public WorkshopResponse updateWorkshop(Long id, WorkshopRequest request) {
        Workshop workshop = workshopRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Workshop", id));

        workshop.setTitle(request.getTitle());
        workshop.setDescription(request.getDescription());
        workshop.setInstructor(request.getInstructor());
        workshop.setCategory(request.getCategory());
        workshop.setLevel(request.getLevel());
        workshop.setDuration(request.getDuration());
        workshop.setScheduleDate(LocalDate.parse(request.getSchedule().getDate()));
        workshop.setScheduleTime(LocalTime.parse(request.getSchedule().getTime()));
        workshop.setMaxParticipants(request.getMaxParticipants());
        if (request.getStatus() != null) workshop.setStatus(request.getStatus());
        if (request.getImageUrl() != null) workshop.setImageUrl(request.getImageUrl());

        return toResponse(workshopRepository.save(workshop));
    }

    @Transactional
    public void deleteWorkshop(Long id) {
        if (!workshopRepository.existsById(id)) {
            throw new ResourceNotFoundException("Workshop", id);
        }
        workshopRepository.deleteById(id);
    }

    @Transactional
    public void incrementParticipants(Long workshopId) {
        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new ResourceNotFoundException("Workshop", workshopId));
        if (workshop.getCurrentParticipants() >= workshop.getMaxParticipants()) {
            throw new BadRequestException("Workshop is fully booked");
        }
        workshop.setCurrentParticipants(workshop.getCurrentParticipants() + 1);
        workshopRepository.save(workshop);
    }

    @Transactional
    public void decrementParticipants(Long workshopId) {
        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new ResourceNotFoundException("Workshop", workshopId));
        if (workshop.getCurrentParticipants() > 0) {
            workshop.setCurrentParticipants(workshop.getCurrentParticipants() - 1);
            workshopRepository.save(workshop);
        }
    }

    public WorkshopResponse toResponse(Workshop workshop) {
        List<MaterialResponse> materials = workshop.getMaterials() == null ? List.of() :
                workshop.getMaterials().stream().map(m -> MaterialResponse.builder()
                        .id(String.valueOf(m.getId()))
                        .name(m.getName())
                        .type(m.getType().name())
                        .url(m.getUrl())
                        .uploadedAt(m.getUploadedAt() != null ? m.getUploadedAt().toString() : null)
                        .workshopId(String.valueOf(workshop.getId()))
                        .build()).collect(Collectors.toList());

        return WorkshopResponse.builder()
                .id(String.valueOf(workshop.getId()))
                .title(workshop.getTitle())
                .description(workshop.getDescription())
                .instructor(workshop.getInstructor())
                .category(workshop.getCategory())
                .level(workshop.getLevel().name())
                .duration(workshop.getDuration())
                .schedule(new ScheduleDto(
                        workshop.getScheduleDate().toString(),
                        workshop.getScheduleTime().toString()))
                .maxParticipants(workshop.getMaxParticipants())
                .currentParticipants(workshop.getCurrentParticipants())
                .status(workshop.getStatus().name())
                .imageUrl(workshop.getImageUrl())
                .materials(materials)
                .createdAt(workshop.getCreatedAt())
                .build();
    }
}
