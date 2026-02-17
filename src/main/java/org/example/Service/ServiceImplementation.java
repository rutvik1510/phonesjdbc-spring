package org.example.Service;

import org.example.Connection.jdbcConnection;
import org.example.dao.Phonedao;
import org.example.dao.Phoneinterface;
import org.example.entity.Phone;

import java.beans.BeanProperty;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class ServiceImplementation implements ServiceInterface {


    Phoneinterface ph;

    public ServiceImplementation(Phonedao ph) {
        this.ph=ph;


    }

    @Override
    public void addPhone(Phone p) {

        if (p.getId() < 0) {
            System.out.println("invalid id");
            return;
        }
        if (p.getBrand() == null) {
            System.out.println("Brand should be given");
            return;

        }
        ph.addPhone(p);
    }

    @Override
    public void removePhone(int id) {
        if (id < 0) {
            System.out.println("Enter valid id");
            return;
        }
        ph.removePhone(id);


    }

    @Override
    public void displayPhones() {
        ph.displayPhones();

    }

    @Override
    public List<Phone> SortByPrice() {
        return ph.SortByPrice();
    }

    @Override
    public List<Phone> SortByBrand() {
        return ph.SortByBrand();
    }

    @Override
    public List<Phone> SortByPriceDesc() {
        return ph.SortByPriceDesc();
    }

    @Override
    public List<Phone> SortByModelDesc() {
        return ph.SortByModelDesc();
    }

    @Override
    public List<Phone> filterByBrand(String brand) {
        return ph.filterByBrand(brand);
    }

    @Override
    public void updatePrice(int id, int price) {
        if (price < 0) {
            System.out.println("Enter correct price");
            return;
        }
        ph.updatePrice(id, price);

    }

    @Override
    public List<Phone> displayStartingWith(char letter) {

       return  ph.displayStartingWith(letter);
    }


}
