package com.trithesh.products1.model;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Generated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@MappedSuperclass  // ✅ Use this to make BaseModel reusable for multiple entities
public class BaseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // ✅ Fix typo: "GeneratedType" → "GenerationType"
    private Integer id;

    private Date createdAt;
    private Date updatedAt;
}
