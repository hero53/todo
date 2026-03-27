package com.example.todo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "todos")
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Le titre est obligatoire")
    @Size(max = 30)
    private String title;
    private String description;
    private boolean termine;
    @NotBlank(message = "le niveau de priorite est obligatoire")
    private String proprete = "MOYENNE";
    private LocalDate dateEcheance;

    //getter et setter
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}
    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}
    public boolean isTermine() {return termine;}
    public void setTermine(boolean termine) {this.termine = termine;}
    public String getProprete() {return proprete;}
    public void setProprete(String proprete) {this.proprete = proprete;}
    public LocalDate getDateEcheance() {return dateEcheance;}
    public void setDateEcheance(LocalDate dateEcheance) {this.dateEcheance = dateEcheance;}

}
