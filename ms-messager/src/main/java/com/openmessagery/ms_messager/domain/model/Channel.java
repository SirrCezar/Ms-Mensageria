package com.openmessagery.ms_messager.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "channels")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Channel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "user_id",
        nullable = false,
        referencedColumnName = "id",
        foreignKey = @ForeignKey(name = "fk_channel_user")
    )
    private User user;

    @Column(nullable = false, unique = true)
    private String identifier;

    @Column(nullable = false)
    private String type;

    private String settings;

    @Builder.Default
    @Column(nullable = false)
    private boolean enabled = true;

}
