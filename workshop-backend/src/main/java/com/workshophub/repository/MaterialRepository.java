package com.workshophub.repository;

import com.workshophub.entity.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {
    List<Material> findByWorkshopId(Long workshopId);
    void deleteByWorkshopId(Long workshopId);
}
