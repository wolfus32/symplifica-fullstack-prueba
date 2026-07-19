package com.api.springboot.springmvc.app.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    private String position;

    @NotBlank(message = "La ciudad es obligatoria")
    private String city;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("employee")
    private List<Benefit> benefit;

    public Employee() {
        benefit = new ArrayList<>();
    }

    public Employee(Long id, String name, String position, String city, Benefit benefit) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.city = city;
        this.benefit = new ArrayList<>();
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<Benefit> getBenefit() {
        return benefit;
    }

    public void setBenefit(List<Benefit> benefit) {
        this.benefit = benefit;
    }
}
