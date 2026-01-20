package com.project.ecommerce.E_Commerce.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jdk.jfr.Label;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    private String itemName;
    private String brand;
    private String description;

    private Integer stock;
    private Integer price;

    private LocalDate releaseDate;

    private String imageName;
    private String imageType;
    @Lob
    private byte[] image;
}


