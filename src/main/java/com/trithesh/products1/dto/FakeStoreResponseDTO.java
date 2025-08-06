package com.trithesh.products1.dto;


import com.fasterxml.jackson.annotation.JsonGetter;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor

public class FakeStoreResponseDTO {
    private Integer id;
    private String title;
    private String category;
    private String description;
    private String imageurl;
}
