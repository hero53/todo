package com.example.todo.dto;

import java.time.LocalDate;

public class TodoResponse {

    private Long id;
    private String title;
    private String description;
    private boolean termine;
    private LocalDate dateEcheance;
    private String proprete;

    public TodoResponse(Long id, String title, String description, boolean termine, LocalDate dateEcheance, String proprete) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.termine = termine;
        this.dateEcheance = dateEcheance;
        this.proprete = proprete;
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
    public String getProprete() {
        return proprete;
    }
}
