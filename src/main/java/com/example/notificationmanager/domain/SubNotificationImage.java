package com.example.notificationmanager.domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "sub_notification_image" , schema ="notification")
public class SubNotificationImage {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name= "id")
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY , cascade = CascadeType.ALL)
    @JoinColumn(name= "sub_notification_id")
    private SubNotification subNotificationId;

    @Column(name="url")
    private String url;

    @CreationTimestamp
    @Column(name = "created_at" , updatable = false)
    private ZonedDateTime createdAt;

}
