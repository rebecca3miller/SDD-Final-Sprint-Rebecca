package com.example.finalsprint.services;

import com.example.finalsprint.entities.Product;
import com.example.finalsprint.repositories.OrderItemRepository;
import com.example.finalsprint.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public String saveProduct(Product product) {
        if (product.getPrice() < 0 || product.getStock() < 0) {
            throw new IllegalArgumentException("Invalid price or stock");
        }

        productRepository.save(product);
        return "Product saved";
    }

    public Optional<Product> getProductById(Long productId) {
        return productRepository.findById(productId);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public List<Product> sortByPrice(List<Product> products) {
        for (int i = 1; i < products.size(); i++) {
            Product current = products.get(i);
            int j = i;

            while (j > 0 && products.get(j - 1).getPrice() <= current.getPrice()) {
                products.set(j,  products.get(j - 1));
                j--;
            }
            products.set(j, current);
        }
        return products;
    }

    public List<Product> sortByStock(List<Product> products) {
        for (int i = 1; i < products.size(); i++) {
            Product current = products.get(i);
            int j = i;

            while (j > 0 && products.get(j - 1).getStock() < current.getStock()) {
                products.set(j,  products.get(j - 1));
                j--;
            }
            products.set(j, current);
        }
        return products;
    }

    public List<Product> getSortedProducts(String by) {
        if ("price".equalsIgnoreCase(by)) {
            return sortByPrice(getAllProducts());
        } else if ("stock".equalsIgnoreCase(by)) {
            return sortByStock(getAllProducts());
        } else {
            throw new IllegalArgumentException("Invalid sorting type");
        }
    }
}
