package org.example.Service;

import org.example.entity.Phone;

import java.util.List;

public interface ServiceInterface {
    void addPhone(Phone p);
    void removePhone(int id);
    void displayPhones();
    List<Phone> SortByPrice();
    List<Phone> SortByBrand();
    List<Phone> SortByPriceDesc();
    List<Phone> SortByModelDesc();
    List<Phone> filterByBrand(String brand);
    void updatePrice(int id, int price);
    List<Phone> displayStartingWith(char letter);
}
