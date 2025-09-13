package com.example.productos.model;

import jakarta.persistence.*;
import org.antlr.v4.runtime.misc.NotNull;
//import jakarta.validation.constraints.*;

@Entity
@Table(name = "products")

public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //@NotBlank(message = "EL NOMBRE ES OBLIGATORIO")
    private String name;

    //@NotNull(message = "Precio Obligatorio")
    //@DecimalMin(value = "0.0", inclusive = flase, message = "Precio diferentre de 0")
    private Double price;

    public Product(){}
    public Product(String name, Double price){
        this.name = name;
        this.price = price;
    }
    public  Long getId() { return  id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName() { this.name = name; }

    public Double getPrice() {return  price; }
    public void setPrice(Double price) {this.price = price; }
}
