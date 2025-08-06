package com.trithesh.products1.repository;

import com.trithesh.products1.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepo  extends JpaRepository<Products,Integer> {


    @Query("Select p from Products p where p.id=id")
    public Products findProductsByid(Integer id);

    @Query("Select p from Products p ")
    public List<Products> findAllProducts();

    @Query("Select p from Products p  where p.price>600 ")
    public List<Products> findProductsByPriceGreaterThan600();

}
