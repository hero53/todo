package com.example.todo.dto;

import java.time.LocalDate;

public class TodoRequest {

    private String title;
    private String description;
    private boolean termine;
    private LocalDate dateEcheance;

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public boolean isTermine() {
        return termine;
    }
    public void setTermine(boolean termine) {
        this.termine = termine;
    }
    public LocalDate getDateEcheance() {
        return dateEcheance;
    }
    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }
}
