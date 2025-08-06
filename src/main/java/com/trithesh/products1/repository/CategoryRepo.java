package com.trithesh.products1.repository;

import com.trithesh.products1.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CategoryRepo extends JpaRepository<Category,Integer> {

    @Query("Select c from Category c  where c.id=id")
    public Category getCategoryByid(int id);

}
