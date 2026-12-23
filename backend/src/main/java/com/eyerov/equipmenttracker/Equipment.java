package com.eyerov.equipmenttracker;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "equipment")
public class Equipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 120)
    private String name;

    @NotBlank
    @Size(max = 80)
    private String type;

    @NotBlank
    @Size(max = 40)
    private String status;

    protected Equipment() {}

    public Equipment(String name, String type, String status) {
        this.name = name;
        this.type = type;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getStatus() { return status; }
    public void update(String name, String type, String status) {
        this.name = name;
        this.type = type;
        this.status = status;
    }
}
