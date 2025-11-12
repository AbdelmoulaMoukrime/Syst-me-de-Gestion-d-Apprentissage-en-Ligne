package com.example.plateforme_cours.model;

import jakarta.persistence.*;

@Entity
public class SupportPedagogique {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String typeSupport; // PDF ou Video
    private String url;

    @ManyToOne
    @JoinColumn(name = "cours_id")
    private Cours cours;

    // --- Getters & Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTypeSupport() { return typeSupport; }
    public void setTypeSupport(String typeSupport) { this.typeSupport = typeSupport; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public Cours getCours() { return cours; }
    public void setCours(Cours cours) { this.cours = cours; }
}
