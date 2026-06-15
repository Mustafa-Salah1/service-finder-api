package com.mustafa.servicefinderapi1.provider.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "provider_images")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "provider_id")
    private Provider provider;
}