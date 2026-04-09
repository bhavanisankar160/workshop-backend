package com.workshophub.service;

import com.workshophub.dto.RegistrationDtos.RegistrationResponse;
import com.workshophub.entity.Registration;
import com.workshophub.entity.User;
import com.workshophub.entity.Workshop;
import com.workshophub.exception.BadRequestException;
import com.workshophub.exception.ResourceNotFoundException;
import com.workshophub.repository.RegistrationRepository;
import com.workshophub.repository.UserRepository;
import com.workshophub.repository.WorkshopRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final WorkshopRepository workshopRepository;
    private final UserRepository userRepository;

    @Transactional
    public RegistrationResponse register(Long workshopId, Long userId) {
        if (registrationRepository.existsByWorkshopIdAndUserId(workshopId, userId)) {
            throw new BadRequestException("You are already registered for this workshop");
        }

        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new ResourceNotFoundException("Workshop", workshopId));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));

        Registration.RegistrationStatus status = workshop.getCurrentParticipants() >= workshop.getMaxParticipants()
                ? Registration.RegistrationStatus.waitlist
                : Registration.RegistrationStatus.confirmed;

        Registration registration = Registration.builder()
                .workshop(workshop)
                .user(user)
                .status(status)
                .build();

        Registration saved = registrationRepository.save(registration);

        if (status == Registration.RegistrationStatus.confirmed) {
            workshop.setCurrentParticipants(workshop.getCurrentParticipants() + 1);
            workshopRepository.save(workshop);
        }

        return toResponse(saved);
    }

    @Transactional
    public void cancel(Long workshopId, Long userId) {
        Registration registration = registrationRepository.findByWorkshopIdAndUserId(workshopId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found"));

        Workshop workshop = registration.getWorkshop();

        if (registration.getStatus() == Registration.RegistrationStatus.confirmed
                && workshop.getCurrentParticipants() > 0) {
            workshop.setCurrentParticipants(workshop.getCurrentParticipants() - 1);
            workshopRepository.save(workshop);
        }

        registrationRepository.delete(registration);
    }

    public List<RegistrationResponse> getByUser(Long userId) {
        return registrationRepository.findByUserId(userId)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<RegistrationResponse> getByWorkshop(Long workshopId) {
        return registrationRepository.findByWorkshopId(workshopId)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<RegistrationResponse> getAll() {
        return registrationRepository.findAll()
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    private RegistrationResponse toResponse(Registration r) {
        return RegistrationResponse.builder()
                .id(String.valueOf(r.getId()))
                .workshopId(String.valueOf(r.getWorkshop().getId()))
                .userId(String.valueOf(r.getUser().getId()))
                .userName(r.getUser().getName())
                .userEmail(r.getUser().getEmail())
                .registeredAt(r.getRegisteredAt())
                .status(r.getStatus().name())
                .build();
    }
}
