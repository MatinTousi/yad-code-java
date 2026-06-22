package com.example.yad_code;

public class Category {
    private long id;
    private String name;
    private long languageId;

    public Category(long id, String name, long languageId) {
        this.id = id;
        this.name = name;
        this.languageId = languageId;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getLanguageId() {
        return languageId;
    }
}

