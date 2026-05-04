package org.example.dgnl003.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;


@Entity
@Table(name = "keyboard_part")
public class KeyboardPart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 5, max = 150, message = "tên phải từ 5-150 ký tự")
    private String partName;

    @NotBlank(message = "Không đc để trống")
    private String manufacturer;
    private Double price;

    @PastOrPresent(message = "Không được là ngày trong tương lai")
    private LocalDate releaseDate;
    private String partImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private ComponentCategory category;
    private Boolean inStock;

    public KeyboardPart() {
    }

    public KeyboardPart(Long id, String partName, String manufacturer, Double price, LocalDate releaseDate, String partImage, ComponentCategory category, Boolean inStock) {
        this.id = id;
        this.partName = partName;
        this.manufacturer = manufacturer;
        this.price = price;
        this.releaseDate = releaseDate;
        this.partImage = partImage;
        this.category = category;
        this.inStock = inStock;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getPartImage() {
        return partImage;
    }

    public void setPartImage(String partImage) {
        this.partImage = partImage;
    }

    public ComponentCategory getCategory() {
        return category;
    }

    public void setCategory(ComponentCategory category) {
        this.category = category;
    }

    public Boolean getInStock() {
        return inStock;
    }

    public void setInStock(Boolean inStock) {
        this.inStock = inStock;
    }
}
