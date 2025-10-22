package se.eli.demo;

import java.util.List;

public interface ProductService {
    Product createProduct(Product product);
    Product findByName(String name);
    List<Product> getAllProducts();
}
