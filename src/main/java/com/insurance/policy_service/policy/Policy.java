package de.emankode.insurance.policy;

import jakarta.persistence.*;

@Entity
public class Policy {
    @Id
    @GeneratedValue
    private Long id;
    private String policyNumber;
    private String type;
    private Double premiumAmount;
    private String status;
}