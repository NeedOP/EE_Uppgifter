package se.eli.demo;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public Product createProduct(Product product) {
        return repository.save(product);
    }

    @Override
    public Product findByName(String name) {
        return repository.findByName(name)
                .orElseThrow(() -> new ProductNotFoundException(name));
    }

    @Override
    public List<Product> getAllProducts() {
        return repository.findAll();
    }
}
