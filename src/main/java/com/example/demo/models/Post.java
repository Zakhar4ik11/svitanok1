package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title, anonse, fullText;
    private int views;

        // Геттери
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAnonse() {
        return anonse;
    }

    public String getFullText() {
        return fullText;
    }

    public int getViews() {
        return views;
    }

    // Сеттери
    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAnonse(String anonse) {
        this.anonse = anonse;
    }

    public void setFullText(String fullText) {
        this.fullText = fullText;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public Post() {
    }
    
    public Post(String title, String anonse, String fullText) {
        this.title = title;
        this.anonse = anonse;
        this.fullText = fullText;
    
    }

}
