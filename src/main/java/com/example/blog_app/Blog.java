package com.example.blog_app;

public class Blog {
    private Long id;
    private String title;
    private String notes;
    private String name;
    
    public Blog(String title, String notes, String name,Long id) {
        this.title = title;
        this.notes = notes;
        this.name=name;
        this.id=id;
    }

    public Blog() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
