package com.example.capstone1.Service;

import com.example.capstone1.Model.Merchant;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.ArrayList;


@Data
@AllArgsConstructor
@Service
public class MerchantService {

    public ArrayList<Merchant> merchants = new ArrayList<>();


    public ArrayList<Merchant> getMerchants() {
        return merchants;
    }


    public void addMerchant(Merchant merchant) {
        merchants.add(merchant);
    }


    public boolean updateMerchant(String id, Merchant merchant) {

        for (int i = 0; i < merchants.size(); i++) {

            if (merchants.get(i).getId().equals(id)) {
                merchants.set(i, merchant);
                return true;
            }
        }
        return false;
    }

    public boolean deleteMerchant(String id) {
        for (int i = 0; i < merchants.size(); i++) {

            if (merchants.get(i).getId().equals(id)) {
                merchants.remove(i);
                return true;
            }
        }
        return false;
    }


    public Merchant getMerchantById(String id) {
        for (int i = 0; i < merchants.size(); i++) {
            if (merchants.get(i).getId().equals(id)) {
                return merchants.get(i);
            }
        }
        return null;
    }

}
