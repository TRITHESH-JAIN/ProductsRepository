package com.trithesh.products1.model;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity

public class Products extends BaseModel{


    private String title;
    private String description;
    private String imageurl;
    private Integer price;

    @ManyToOne
    @JoinColumn(name = "category_id")  // This creates the foreign key column in Products table
    private Category category;

}
