package com.openmessagery.ms_messager.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_message_user"))
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "campaign_id", nullable = false, referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_message_campaign"))
    private Campaign campaign;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "channel_id", nullable = false, referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_message_channel"))
    private Channel channel;

    @Column(nullable = false)
    private String recipient;

    @Column(name = "content_original", nullable = false)
    private String contentOriginal;

    @Column(name = "content_ai_refined")
    private String contentAiRefined;

    @Column(nullable = false)
    @Builder.Default
    private String status = "SCHEDULED";

    @Column(name = "observation")
    private String observation;

    @Column(name = "scheduled_at")
    private LocalDateTime scheduledAt;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
