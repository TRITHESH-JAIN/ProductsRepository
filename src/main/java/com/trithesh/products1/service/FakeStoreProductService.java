package com.trithesh.products1.service;

import com.trithesh.products1.dto.FakeStoreResponseDTO;
import com.trithesh.products1.model.Products;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestOperations;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityReturnValueHandler;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service("FakeStoreProductService")
public class FakeStoreProductService implements ProductService {

    @Autowired
    private RestTemplate res;

    public FakeStoreProductService(RestTemplate res){
        this.res=res;
    }

    @Override
    public Products getProductsByid(Integer id){
          Products p =new Products();
        ResponseEntity<FakeStoreResponseDTO> fakestore=res.getForEntity("https://fakestoreapi.com/products/"+id, FakeStoreResponseDTO.class);
        FakeStoreResponseDTO response=fakestore.getBody();
        if(response==null){
            throw new IllegalArgumentException("FakeStoreProduct not found");
        }
        p=converttoproduct(response);
        return p;
    }
    public Products converttoproduct(FakeStoreResponseDTO response){
        Products p=new Products();
        p.setTitle(response.getTitle());
        p.setDescription(response.getDescription());
        p.setImageurl(response.getImageurl());
        return p;
    }

    @Override
    public List<Products> getAllProducts() {
        List<Products> products=new ArrayList<>();
        ResponseEntity<FakeStoreResponseDTO[]> response=res.getForEntity("https://fakestoreapi.com/products",
                FakeStoreResponseDTO[].class);

        for(FakeStoreResponseDTO dto:response.getBody()){
products.add(converttoproduct(dto));
        }
        return products;
    }
    @Override
    public Products createProducts(String title,String imageurl,String description,Integer price){
        Products response;

        FakeStoreResponseDTO fp=new FakeStoreResponseDTO();
        fp.setTitle(title);
        fp.setDescription(description);
        fp.setImageurl(imageurl);
        ResponseEntity<FakeStoreResponseDTO> response1=res.postForEntity("https://fakestoreapi.com/products",fp, FakeStoreResponseDTO.class);
        response = converttoproduct(response1.getBody());
        return response;

    }

    @Override
    public void deleteProducts(Integer id){
        String url="https://fakestoreapi.com/products/"+id;
        try{
            res.delete(url);

        }
        catch(HttpClientErrorException.NotFound e){
            throw new RuntimeException("Product not found id"+id);
        }
        catch(Exception e){
            throw new RuntimeException("Failed to delete product with id"+id);
        }
    }

    @Override
    public Products updateProducts(Integer id, String title, String imageurl, String description, Integer price) {
        String url = "https://fakestoreapi.com/products/" + id;

        // Create the request DTO to send to the Fake Store API
        FakeStoreResponseDTO request = new FakeStoreResponseDTO();
        request.setTitle(title);
        request.setImageurl(imageurl);
        request.setDescription(description);


        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Wrap the request + headers
        HttpEntity<FakeStoreResponseDTO> entity = new HttpEntity<>(request, headers);

        try {
            // Make PUT request
            ResponseEntity<FakeStoreResponseDTO> responseEntity = res.exchange(
                    url,
                    HttpMethod.PUT,
                    entity,
                    FakeStoreResponseDTO.class
            );

            FakeStoreResponseDTO updatedResponse = responseEntity.getBody();

            if (updatedResponse == null) {
                throw new RuntimeException("Failed to update product with id " + id);
            }

            return converttoproduct(updatedResponse);
        } catch (HttpClientErrorException.NotFound e) {
            throw new RuntimeException("Product not found with id " + id);
        } catch (Exception e) {
            throw new RuntimeException("Failed to update product with id " + id + ": " + e.getMessage());
        }
    }
    public List<Products> getProductsGreaterthan60(){
List<Products> p=new ArrayList<>();
return p;
    }
    public Page<Products> getPaginatedproducts(int pageNo, int pageSize) {
        // Step 1: Get all products from FakeStore API
        String url = "https://fakestoreapi.com/products";
        RestOperations restTemplate;
        Products[] allProducts = res.getForObject(url, Products[].class);

        if (allProducts == null) {
            return Page.empty();
        }

        List<Products> productList = Arrays.asList(allProducts);

        // Step 2: Manual pagination
        int total = productList.size();
        int start = Math.min(pageNo * pageSize, total);
        int end = Math.min(start + pageSize, total);

        List<Products> paginatedList = productList.subList(start, end);

        Pageable pageable = PageRequest.of(pageNo, pageSize);

        return new PageImpl<>(paginatedList, pageable, total);
    }




}
