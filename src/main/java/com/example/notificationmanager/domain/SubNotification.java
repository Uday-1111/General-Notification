package com.example.notificationmanager.domain;

import com.example.notificationmanager.Enum.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="sub_notification" , schema = "notification")
public class SubNotification {
   @Id
   @GeneratedValue(strategy = GenerationType.UUID)
   @Column(name= "id")
    private UUID id;

   @ManyToOne(fetch = FetchType.LAZY , cascade = CascadeType.ALL)
   @JoinColumn(name = "notification_id")
   private Notification notificationId;

   @Column(name ="name")
    private String name;
    @Column(name = "purpose")
    private  String purpose;
   @Column(name = "title")
    private String title;

   @Column(name= "display_message")
    private String displayMessage;

   @Column(name = "has_button")
   @Builder.Default
    private boolean hasButton = false;

   @Column(name="image_url")
    private String imageUrl;

   @Column(name= "has_image")
   @Builder.Default
   private boolean hasImage = false;

   @CreationTimestamp
   @Column(name = "created_at" , updatable = false)
    private ZonedDateTime createdAt;

   @UpdateTimestamp
   @Column(name = "updated_at")
    private ZonedDateTime updatedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status" , columnDefinition = "flag_enum")
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private Status status = Status.DEACTIVATE;
}
