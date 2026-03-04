package com.openmessagery.ms_messager.domain.repository;

import com.openmessagery.ms_messager.domain.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    Page<Message> findByCampaignId(Long campaignId, Pageable pageable);

    List<Message> findByStatusAndCampaignId(String status, Long campaignId);

}
