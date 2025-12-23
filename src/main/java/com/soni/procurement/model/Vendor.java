package com.soni.procurement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vendors")
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String status;

    //  CORRECT GETTERS
    public Long getId() {
        return id;
    }

    public String getName() {      // return type String
        return name;               // return actual field
    }

    public String getEmail() {
        return email;
    }

    public String getStatus() {
        return status;
    }

    //  SETTERS
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
