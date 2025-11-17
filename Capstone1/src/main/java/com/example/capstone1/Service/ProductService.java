package com.example.capstone1.Service;

import com.example.capstone1.Model.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.ArrayList;


@Data
@AllArgsConstructor
@Service
public class ProductService {

    public ArrayList<Product> products = new ArrayList<>();

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }


    public boolean updateProduct(String id, Product product) {
        for (int i = 0; i < products.size(); i++) {

            if (products.get(i).getId().equals(id)) {

                products.set(i, product);
                return true;
            }
        }
        return false;
    }


    public boolean deleteProduct(String id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {

                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public Product getProductById(String id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                return products.get(i);
            }
        }
        return null;
    }
//هذي الخامسه الي سويتها يعطيه منتجات حسب ميزانيته
    public ArrayList<Product> getProductsByBudget(double budget) {

        ArrayList<Product> result = new ArrayList<>();

        for (int i = 0; i < products.size(); i++) {

            Product p = products.get(i);

            if (p.getPrice() <= budget) {
                result.add(p);
            }
        }

        return result;
    }
// الاكسترا اند بوينت الاولى من الثلاثه يطلع لي منتجات حسب التصنيف
    public ArrayList<Product> getProductsByCategory(String categoryId) {

        ArrayList<Product> result = new ArrayList<>();

        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            if (p.getCategoryId().equals(categoryId)) {
                result.add(p);
            }
        }

        return result;
    }

//الثانيه للاضافات تكون يطلع سعر من الاقل للاعلى
    public ArrayList<Product> getProductsSortedByPrice() {

        ArrayList<Product> sorted = new ArrayList<>(products);

        sorted.sort((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()));

        return sorted;
    }

}
