package com.k8s.address_service.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "address_table")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long studentId;
    private String city;
    private String state;
    private String country;
    private String pincode;

    protected Address() {
    }

    public Address(Long studentId, String city, String state, String country, String pincode) {
        this.studentId = studentId;
        this.city = city;
        this.state = state;
        this.country = country;
        this.pincode = pincode;
    }
}
