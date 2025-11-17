package com.example.capstone1.Service;
import com.example.capstone1.Model.Merchant;
import com.example.capstone1.Model.MerchantStock;
import com.example.capstone1.Model.Product;
import com.example.capstone1.Model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@Service
public class MerchantStockService {

    public ArrayList<MerchantStock> merchantStocks = new ArrayList<>();

//crud
    public ArrayList<MerchantStock> getMerchantStocks() {
        return merchantStocks;
    }

    public void addMerchantStock(MerchantStock merchantStock) {
        merchantStocks.add(merchantStock);
    }

    public boolean updateMerchantStock(String id, MerchantStock merchantStock) {

        for (int i = 0; i < merchantStocks.size(); i++) {

            if (merchantStocks.get(i).getId().equals(id)) {
                merchantStocks.set(i, merchantStock);
                return true;
            }
        }
        return false;
    }

    public boolean deleteMerchantStock(String id) {

        for (int i = 0; i < merchantStocks.size(); i++) {

            if (merchantStocks.get(i).getId().equals(id)) {
                merchantStocks.remove(i);
                return true;
            }
        }
        return false;
    }


    //الاندبوينت الاولى ان التاجر يقدر يضيف من مخزون المنتجات لحق التاجر
    public boolean addStock(String productId, String merchantId, int amount) {
        for (int i = 0; i < merchantStocks.size(); i++) {
            MerchantStock ms = merchantStocks.get(i);
            if (ms.getProductId().equals(productId) &&
                    ms.getMerchantId().equals(merchantId)) {
                ms.setStock(ms.getStock() + amount);
                return true;
            }
        }
        return false;
    }

//الاند بوينت الثانيه هذي تخلي المستخدم يشتري مباشره
    public String buyProduct(String userId, String productId, String merchantId, UserService userService, ProductService productService) {
        User user = userService.getUserById(userId);
        if (user == null) {
            return "User not found";
        }

        Product product = productService.getProductById(productId);
        if (product == null) {
            return "Product not found";
        }

        for (int i = 0; i < merchantStocks.size(); i++) {

            MerchantStock ms = merchantStocks.get(i);

            if (ms.getProductId().equals(productId) &&
                    ms.getMerchantId().equals(merchantId)) {

                if (ms.getStock() <= 0) {
                    return "Out of stock";
                }

                if (user.getBalance() < product.getPrice()) {
                    return "Insufficient balance";
                }

                ms.setStock(ms.getStock() - 1);
                user.setBalance(user.getBalance() - product.getPrice());

                return "Success";
            }
        }

        return "Merchant stock not found";
    }

    //هذي اول اكسترا اند بوينت هذي لو يبي منتج يقدر يطلع له كل التجار الي عندهم مثله ويقدر يشوف الاسعار والفرق بينهم
    public ArrayList<String> compareMerchantsSimple(String productId, ProductService productService) {
        ArrayList<String> result = new ArrayList<>();
        Product product = productService.getProductById(productId);
        if (product == null) {
            return result;
        }
        double price = product.getPrice();
        for (int i = 0; i < merchantStocks.size(); i++) {
            MerchantStock ms = merchantStocks.get(i);
            if (ms.getProductId().equals(productId)) {
                String line = "Merchant: " + ms.getMerchantId() + " | Stock: " + ms.getStock() + " | Price: " + price;
                result.add(line);
            }
        }
        return result;
    }

//هذي ثاني وحدة افكر فيها انه يقدر يجمد المنتج لين يدفع
    public String freezeProduct(String userId, String productId, String merchantId,
                                UserService userService,
                                ProductService productService,
                                MerchantService merchantService) {

        User user = userService.getUserById(userId);
        if (user == null) {
            return "User not found";
        }

        Product product = productService.getProductById(productId);
        if (product == null) {
            return "Product not found";
        }

        Merchant merchant = merchantService.getMerchantById(merchantId);
        if (merchant == null) {
            return "Merchant not found";
        }

        for (int i = 0; i < merchantStocks.size(); i++) {

            MerchantStock ms = merchantStocks.get(i);

            if (ms.getProductId().equals(productId) &&
                    ms.getMerchantId().equals(merchantId)) {

                if (ms.getStock() <= 0) {
                    return "Out of stock";
                }

                ms.setStock(ms.getStock() - 1);

                return "Frozen successfully";
            }
        }

        return "Merchant not found";
    }

    //هذي مدري اعتبرها ثالث ولا مع الثانيه بس انه يقدر يفك التجميد
    public String unfreezeProduct(String userId, String productId, String merchantId, UserService userService, ProductService productService, MerchantService merchantService) {

        User user = userService.getUserById(userId);
        if (user == null) {
            return "User not found";
        }
        Product product = productService.getProductById(productId);
        if (product == null) {
            return "Product not found";
        }
        Merchant merchant = merchantService.getMerchantById(merchantId);
        if (merchant == null) {
            return "Merchant not found";
        }
        for (int i = 0; i < merchantStocks.size(); i++) {
            MerchantStock ms = merchantStocks.get(i);

            if (ms.getProductId().equals(productId) &&
                    ms.getMerchantId().equals(merchantId)) {

                ms.setStock(ms.getStock() + 1);

                return "Unfrozen successfully";
            }
        }
        return "Merchant not found";
    }


    //رابع وحدة اسويها يصير سله مشتركة بينهم
    public Object createSharedCart(String user1, String user2, ArrayList<String> productIds, UserService userService, ProductService productService) {

        User u1 = userService.getUserById(user1);
        if (u1 == null) {
            return "User 1 not found";
        }

        User u2 = userService.getUserById(user2);
        if (u2 == null) {
            return "User 2 not found";
        }

        ArrayList<Product> products = new ArrayList<>();

        for (int i = 0; i < productIds.size(); i++) {

            Product p = productService.getProductById(productIds.get(i));

            if (p == null) {
                return "Invalid product in list";
            }

            products.add(p);
        }
        java.util.HashMap<String, Object> sharedCart = new java.util.HashMap<>();
        sharedCart.put("owner", user1);
        sharedCart.put("partner", user2);
        sharedCart.put("products", products);
        return sharedCart;
    }
//هذي سادس وحدة اقدر اشوف تقييم التاجر بناء على عدد مخزونه ومنتجاته وهيك

    public String getMerchantCredibility(String merchantId) {

        int productCount = 0;
        int totalStock = 0;
        for (int i = 0; i < merchantStocks.size(); i++) {

            MerchantStock ms = merchantStocks.get(i);

            if (ms.getMerchantId().equals(merchantId)) {
                productCount++;
                totalStock += ms.getStock();
            }
        }

        if (productCount == 0) {
            return "Merchant not found";
        }

        double avgStock = (double) totalStock / productCount;
        if (productCount >= 5 && avgStock <= 10) {
            return "High";
        }

        if (productCount >= 3 && avgStock <= 20) {
            return "Medium";
        }
        return "Low";
    }

    //هذي الثالثه والاخيره اخيرا يطلع لي كل المنتجات الي يبيعها تاجر معين
    public ArrayList<Product> getProductsByMerchant(String merchantId, ProductService productService) {

        ArrayList<Product> result = new ArrayList<>();

        for (int i = 0; i < merchantStocks.size(); i++) {

            MerchantStock ms = merchantStocks.get(i);

            if (ms.getMerchantId().equals(merchantId)) {

                Product p = productService.getProductById(ms.getProductId());

                if (p != null) {
                    result.add(p);
                }
            }
        }

        return result;
    }

}
