package com.dev.cmgeotech.entity;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;

@Entity
@Table(name = "roles")
public class Role implements GrantedAuthority {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Long id; // switched to Long to align with your choice

    @Column(name = "role_name", nullable = false, unique = true)
    private String roleName;

    // --- Constructors ---
    public Role() {}

    public Role(String roleName) {
        this.roleName = roleName;
    }

    // --- Getters/Setters ---
    public Long getId() {
        return id;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    // --- GrantedAuthority implementation ---
    @Override
    public String getAuthority() {
        // Spring Security expects role names prefixed with "ROLE_"
        // So store "ADMIN" in DB, and this will return "ROLE_ADMIN"
        if (roleName != null && !roleName.startsWith("ROLE_")) {
            return "ROLE_" + roleName;
        }
        return roleName;
    }

    @Override
    public String toString() {
        return getAuthority();
    }
}
