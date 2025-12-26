package edu.icet.ecom.service;

import edu.icet.ecom.model.Product;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProductService {

    public List<Product> getProducts(){
//  ----    Create new product
//        Product prd1 = new Product("T-Shirt", "Crew New T-Shirt", 200.00);
//        Product prd2 = new Product("Shirt", "Long Sleeve Shirt", 500.00);
//        Product prd3 = new Product("Shoe", "Beautiful Shoe", 1200.00);

//  ----    Create an arrayList
//        ArrayList<Product> products = new ArrayList<Product>();

//  ----    Add products into the array list
//        products.add(prd1);
//        products.add(prd2);
//        products.add(prd3);

//  ---   Create a list and add products to the list.
//        List<Product> list = Arrays.asList(prd1, prd2, prd3);
//
//        return list;

/*-------------This is the most memory optimize code-----------------*/
        return Arrays.asList(new Product("T-Shirt", "Crew New T-Shirt", 200.00),
                new Product("Shirt", "Long Sleeve Shirt", 500.00),
                new Product("Shoe", "Beautiful Shoe", 1200.00));
    }
}
