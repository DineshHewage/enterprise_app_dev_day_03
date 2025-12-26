package edu.icet.ecom.controller;

import edu.icet.ecom.model.Product;
import edu.icet.ecom.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController//Do not send any network request that comes from the browser to Product or ProductService class.
public class ProductController {
    @GetMapping("/product") //Execute below method if the network request come from the browser which has "/product"
    List<Product> getProducts() {
        ProductService service = new ProductService();
        List<Product> products = service.getProducts();
        System.out.println(products);
        return products;
    }

    @GetMapping("/ping")
    String healthCheck() {
        return "pong";
    }
}
