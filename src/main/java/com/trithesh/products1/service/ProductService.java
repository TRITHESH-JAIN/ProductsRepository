package com.trithesh.products1.service;

import com.trithesh.products1.model.Products;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface ProductService {

    public Products getProductsByid(Integer id);
    public List<Products> getAllProducts();
    public Products createProducts(String title,String imageurl,String description,Integer price);
    public void deleteProducts(Integer id);
    public Products updateProducts(Integer id,
                                   String title,String imageurl,String description,Integer price);
    public List<Products> getProductsGreaterthan60();
    public Page<Products> getPaginatedproducts(int pageNo, int pageSize);
}
