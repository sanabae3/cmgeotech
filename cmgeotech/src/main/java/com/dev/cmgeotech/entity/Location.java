package com.dev.cmgeotech.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "locations") // plural matches DDL
public class Location {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "location_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    @Column(name = "site_code", length = 50)
    private String siteCode;

    @Column(name = "site_name", length = 255)
    private String siteName;

    // getters/setters
    public Long getId() { return id; }
    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }
    public String getSiteCode() { return siteCode; }
    public void setSiteCode(String siteCode) { this.siteCode = siteCode; }
    public String getSiteName() { return siteName; }
    public void setSiteName(String siteName) { this.siteName = siteName; }
}
