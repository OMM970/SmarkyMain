package org.example.samrky.CustomerManagementService.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "distributor")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributorEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "distributor_id")
    private Long distributorId;


    @Column(name = "company_name", nullable = false)
    private String companyName;


    @Column(name = "contact_person", nullable = false)
    private String contactPerson;


    @Column(name = "email", nullable = false, unique = true)
    private String email;


    @Column(name = "phone_number", nullable = false)
    private String phoneNumber;


    @Column(name = "address", nullable = false)
    private String address;


    @Column(name = "status", nullable = false)
    private String status;


    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

}