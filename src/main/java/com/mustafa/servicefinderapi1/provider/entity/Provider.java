package com.mustafa.servicefinderapi1.provider.entity;

import com.mustafa.servicefinderapi1.service.entity.ServiceEntity;
import jakarta.persistence.*;
import lombok.*;
import com.mustafa.servicefinderapi1.user.entity.User;

@Entity
@Table(name = "providers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Provider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String phone;

    @Column(length = 500)
    private String description;

    private String city;

    private Double latitude;

    private Double longitude;

    private String coverImage;

    @ManyToOne
    @JoinColumn(name = "service_id")
    private ServiceEntity service;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}