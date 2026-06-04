package com.example.blog_app;

public class Blog {
    private String title;
    private String notes;
    private String name;
    
    public Blog(String title, String notes, String name) {
        this.title = title;
        this.notes = notes;
        this.name=name;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }
    
    public String getName(){
        return name;
    }
    
}
