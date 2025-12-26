package edu.icet.ecom.model;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Product {
    private String name;
    private String description;
    private Double price;
}
