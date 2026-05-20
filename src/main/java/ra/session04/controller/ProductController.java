package ra.session04.controller;

import org.springframework.web.bind.annotation.*;
import ra.session04.model.Product;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    public ProductController() {

        products.add(new Product("P001",
                "Laptop Dell", 20000, 10));

        products.add(new Product("P002",
                "iPhone 15", 30000, 5));
    }

    // GET ALL
    @GetMapping
    public List<Product> getProducts() {
        return products;
    }

    // POST - CREATE
    @PostMapping
    public Product createProduct(@RequestBody Product product) {

        products.add(product);

        return product;
    }

    // PUT - UPDATE
    @PutMapping("/{productId}")
    public Object updateProduct(
            @PathVariable String productId,
            @RequestBody Product updatedProduct) {

        for (Product product : products) {

            if (product.getProductId().equals(productId)) {

                product.setProductName(
                        updatedProduct.getProductName());

                product.setPrice(
                        updatedProduct.getPrice());

                product.setStock(
                        updatedProduct.getStock());

                return product;
            }
        }

        return "Product ID not found!";
    }

    // DELETE
    @DeleteMapping("/{productId}")
    public String deleteProduct(
            @PathVariable String productId) {

        for (Product product : products) {

            if (product.getProductId().equals(productId)) {

                products.remove(product);

                return "Delete product successfully!";
            }
        }

        return "Product ID not found!";
    }
}