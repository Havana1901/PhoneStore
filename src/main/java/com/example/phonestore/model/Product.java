package com.example.phonestore.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Size(min = 2, message = "Product name must be at least 2 characters")
    @NotEmpty(message = "Name must not be null")
    private String name;

    private String brand;

    @NotNull
    @PositiveOrZero(message = "Price must be zero or positive")
    private double price;

    private String image;

    @NotNull
    @Min(value = 0, message = "Quantity must be zero or more")
    private int quantity;

    @Column(length = 1000)
    private String description;
}

