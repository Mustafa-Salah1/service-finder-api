package com.mustafa.servicefinderapi1.request.entity;

import com.mustafa.servicefinderapi1.provider.entity.Provider;
import com.mustafa.servicefinderapi1.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "service_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "provider_id")
    private Provider provider;

    @Column(nullable = false)
    private LocalDate requestDate;

    @Column(nullable = false)
    private LocalTime requestTime;

    @Column(nullable = false)
    private Integer estimatedDurationMinutes;

    @Column(length = 1000)
    private String notes;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public LocalDateTime getStartDateTime() {
        return LocalDateTime.of(
                requestDate,
                requestTime
        );
    }

    public LocalDateTime getEndDateTime() {
        return getStartDateTime()
                .plusMinutes(
                        estimatedDurationMinutes
                );
    }
}