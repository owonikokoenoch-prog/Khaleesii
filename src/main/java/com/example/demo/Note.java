package com.example.demo;

import jakarta.persistence.*;

@Entity
public class Note {
    @Id private String code;
    @Column(columnDefinition = "text" )private String text;
    protected Note() {}
    public Note(String code, String text) {
        this.code = code;
        this.text = text;
    }
    public String getText() {
        return text;
    }
}
