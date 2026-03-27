package com.example.todo.dto;

import java.time.LocalDate;

public class TodoResponse {

    private Long id;
    private String title;
    private String description;
    private boolean termine;
    private LocalDate dateEcheance;

    public TodoResponse(Long id, String title, String description, boolean termine, LocalDate dateEcheance) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.termine = termine;
        this.dateEcheance = dateEcheance;
    }

    //getter
    public Long getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public boolean isTermine() {
        return termine;
    }
    public LocalDate getDateEcheance() {
        return dateEcheance;
    }
}
