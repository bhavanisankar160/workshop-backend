package com.workshophub.repository;

import com.workshophub.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    List<Registration> findByUserId(Long userId);

    List<Registration> findByWorkshopId(Long workshopId);

    Optional<Registration> findByWorkshopIdAndUserId(Long workshopId, Long userId);

    boolean existsByWorkshopIdAndUserId(Long workshopId, Long userId);

    long countByWorkshopId(Long workshopId);

    long countByStatus(Registration.RegistrationStatus status);

    @Query("SELECT r FROM Registration r WHERE r.user.id = :userId AND r.status != 'cancelled'")
    List<Registration> findActiveByUserId(@Param("userId") Long userId);
}
