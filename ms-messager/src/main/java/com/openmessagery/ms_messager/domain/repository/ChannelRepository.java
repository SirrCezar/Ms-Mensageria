package com.openmessagery.ms_messager.domain.repository;

import com.openmessagery.ms_messager.domain.model.Channel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface ChannelRepository extends JpaRepository<Channel, Long> {

    Optional<Channel> findByIdentifier(String identifier);
    List<Channel> findByUserId(Long userId);
    List<Channel> findByType(String type);
    List<Channel> findByUserIdAndEnabledTrue(Long userId);
    boolean existsByIdentifier(String identifier);

} 