package com.dev.cmgeotech.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "technicians")
public class Technician {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "technician_id")
    private Long id;

    @Column(name = "tech_code", unique = true, length = 50)
    private String techCode;

    @Column(name = "full_name", length = 255)
    private String fullName;

    @Column(length = 255)
    private String email;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // getters/setters
    public Long getId() { return id; }
    public String getTechCode() { return techCode; }
    public void setTechCode(String techCode) { this.techCode = techCode; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
