package com.insurance.policy_service.claim;

import jakarta.persistence.*;

@Entity
public class Claim {
    @Id
    @GeneratedValue
    private Long id;
    private Double amount;
    private String status;
}