package com.workshophub.repository;

import com.workshophub.entity.Workshop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WorkshopRepository extends JpaRepository<Workshop, Long> {

    List<Workshop> findByStatus(Workshop.Status status);

    List<Workshop> findByCategory(String category);

    List<Workshop> findByLevel(Workshop.Level level);

    @Query("SELECT w FROM Workshop w WHERE " +
           "(:search IS NULL OR LOWER(w.title) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(w.description) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(w.instructor) LIKE LOWER(CONCAT('%', :search, '%'))) AND " +
           "(:category IS NULL OR w.category = :category) AND " +
           "(:level IS NULL OR w.level = :level) AND " +
           "(:status IS NULL OR w.status = :status)")
    List<Workshop> findWithFilters(
            @Param("search") String search,
            @Param("category") String category,
            @Param("level") Workshop.Level level,
            @Param("status") Workshop.Status status);

    long countByStatus(Workshop.Status status);
}
