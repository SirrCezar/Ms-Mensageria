package com.openmessagery.ms_messager.domain.repository;

import com.openmessagery.ms_messager.domain.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long> {

    List<Campaign> findByUserId(Long userId);

    Page<Campaign> findByUserId(Long userId, Pageable pageable);

    List<Campaign> findByNameContainingIgnoreCaseAndUserId(String name, Long userId);

    List<Campaign> findByStatus(String status);

    List<Campaign> findByUserIdAndStatus(Long userId, String status);
}