package com.trithesh.products1.service;

import com.trithesh.products1.model.Products;
import com.trithesh.products1.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service("selfProductService")
public class selfProductService implements ProductService {

    @Autowired
    private ProductRepo pr;

    public selfProductService(ProductRepo pr){
        this.pr=pr;
    }

    @Override
    public Products getProductsByid(Integer id){
        if(id==null || id>2000){
            throw new IllegalArgumentException("id is not null or greater than 2000");
        }
        return pr.findProductsByid(id);
    }

    @Override
    public List<Products> getAllProducts(){
        List<Products> all=pr.findAllProducts();

        return all;
    }
    @Override
    public Products createProducts(String title,String imageurl,String description,Integer price){
        Products p=new Products();
        p.setTitle(title);
        p.setImageurl(imageurl);
        p.setDescription(description);
        p.setPrice(price);
        p.setCreatedAt(new Date());
        p.setUpdatedAt(new Date());
        Products products=pr.save(p);
        return products;
    }
    @Override
    public void deleteProducts(Integer id) {
        if (!pr.existsById(id)) {
            throw new IllegalArgumentException("Id does not exist");
        }
        pr.deleteById(id);
    }

    @Override
    public Products updateProducts(Integer id,
                                   String title,String imageurl,String description,Integer price){

        Products p =pr.findById(id).orElseThrow(()->new IllegalArgumentException("Id not found"));
        p.setTitle(title);
        p.setImageurl(imageurl);
        p.setPrice(price);
        p.setDescription(description);
        Products pro=pr.save(p);
        return pro;
    }
    @Override
    public List<Products> getProductsGreaterthan60(){

        List<Products> pre=pr.findProductsByPriceGreaterThan600();
        return pre;
    }
    public Page<Products> getPaginatedproducts(int pageNo, int pageSize) {
        // Define sort by title in ascending order
        String sortBy = "title";

        Pageable pageable = PageRequest.of(pageNo, pageSize, Sort.by(Sort.Direction.ASC, sortBy));

        return pr.findAll(pageable);
    }


}
