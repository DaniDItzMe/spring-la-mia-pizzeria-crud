package org.lessons.java.pizzeria.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "pizza")
public class Pizza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    @Size(max = 30, message = "Il nome della pizza non puo superare i 30 caratteri.")
    @NotBlank(message = "Il nome della pizza non puo essere nullo o vuoto")
    private String name;

    @Column(nullable = false)
    @Size(max = 200, message = "La descrizione non può superare i 200 caratteri per limiti tecnici.")
    @NotBlank(message = "La descrizione della pizza non puo essere nullo o vuoto.")
    @Lob
    private String description;

    @Column(nullable = false)
    private String image;

    @Column(nullable = false)
    @NotNull(message = "La pizza deve avere un prezzo.")
    @DecimalMin(value = "1", message = "La pizza deve avere un prezzo uguale o superiore a 1")
    private BigDecimal price;

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return this.image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %.2f", this.name, this.description, this.image, this.price);
    }
}
