package org.example.dgnl003.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import java.util.List;


@Entity
@Table(name = "component_category")
public class ComponentCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 5, max = 150, message = "tên phải từ 5-150 ký tự")
    private String name;
    private String description;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<KeyboardPart> parts;

    public ComponentCategory() {
    }

    public ComponentCategory(Long id, String name, String description, List<KeyboardPart> parts) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.parts = parts;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<KeyboardPart> getParts() {
        return parts;
    }

    public void setParts(List<KeyboardPart> parts) {
        this.parts = parts;
    }
}


