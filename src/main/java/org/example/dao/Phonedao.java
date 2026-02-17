package org.example.dao;

import org.example.Connection.jdbcConnection;
import org.example.entity.Phone;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.context.annotation.Bean;


public class Phonedao implements Phoneinterface {




    @Override
    public void addPhone(Phone p) {
        String sql = "insert into Phone(id,name,brand,model,battery,price,date) Values(?,?,?,?,?,?,?)";
        try(Connection con = jdbcConnection.getConnection();
         PreparedStatement prep= con.prepareStatement(sql)){
             prep.setInt(1,p.getId());
             prep.setString(2,p.getName());
             prep.setString(3,p.getBrand());
             prep.setString(4,p.getModel());
             prep.setInt(5,p.getBattery());
             prep.setInt(6,p.getPrice());
             prep.setDate(7,p.getDate());
             int re= prep.executeUpdate();
            System.out.println("added phone " + p.getName());




        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void removePhone(int id) {
        String sql = "delete from Phone where id = ?";
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement prep = connection.prepareStatement(sql)) {
            prep.setInt(1, id);
            int affected = prep.executeUpdate();
            if (affected > 0) {
                System.out.println("Removed phone with id=" + id);
            } else {
                System.out.println("No phone found with id=" + id);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void displayPhones() {
        String sql = "SELECT * from  Phone";
        try(Connection connection = jdbcConnection.getConnection();
             PreparedStatement prep = connection.prepareStatement(sql)) {
            ResultSet resultSet =  prep.executeQuery();
            while(resultSet.next()){
                int id= resultSet.getInt("id");
                String name = resultSet.getString("name");
                String brand = resultSet.getString("brand");
                String model = resultSet.getString("model");
                int battery= resultSet.getInt("battery");
                int price = resultSet.getInt("price");
                Date date= resultSet.getDate("date");
                System.out.println("id" + id + "name"+ name + "brand"+brand + "model"+model+ "battery"+battery+ "price"+price+ "date" + date);




            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<Phone> SortByPrice() {
        List<Phone> list = new ArrayList<>();
        String sql = "select * from Phone order by price ";
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement prep = connection.prepareStatement(sql)) {
            ResultSet resultSet = prep.executeQuery();
            while (resultSet.next()) {
                Phone p = new Phone();
                p.setId(resultSet.getInt("id"));
                p.setName(resultSet.getString("name"));
                p.setBrand(resultSet.getString("brand"));
                p.setModel(resultSet.getString("model"));
                p.setBattery(resultSet.getInt("battery"));
                p.setPrice(resultSet.getInt("price"));
                p.setDate(resultSet.getDate("date"));
                list.add(p);


            }

        } catch (SQLException e) {
            throw new RuntimeException(e);


        }
        return list;
    }


    @Override
    public List<Phone> SortByBrand() {
        List<Phone> list = new ArrayList<>();
        String sql = "select * from Phone order by brand";
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement prep = connection.prepareStatement(sql)) {
            ResultSet rs = prep.executeQuery();
            while (rs.next()) {
                Phone p = new Phone();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setBrand(rs.getString("brand"));
                p.setModel(rs.getString("model"));
                p.setBattery(rs.getInt("battery"));
                p.setPrice(rs.getInt("price"));
                p.setDate(rs.getDate("date"));
                list.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public List<Phone> SortByPriceDesc() {
        List<Phone> list = new ArrayList<>();
        String sql = "select * from Phone order by price desc";
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement prep = connection.prepareStatement(sql)) {
            ResultSet rs = prep.executeQuery();
            while (rs.next()) {
                Phone p = new Phone();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setBrand(rs.getString("brand"));
                p.setModel(rs.getString("model"));
                p.setBattery(rs.getInt("battery"));
                p.setPrice(rs.getInt("price"));
                p.setDate(rs.getDate("date"));
                list.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public List<Phone> SortByModelDesc() {

        List<Phone> list = new ArrayList<>();
        String sql = "select * from Phone order by model desc";
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement prep = connection.prepareStatement(sql)) {
            ResultSet rs = prep.executeQuery();
            while (rs.next()) {
                Phone p = new Phone();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setBrand(rs.getString("brand"));
                p.setModel(rs.getString("model"));
                p.setBattery(rs.getInt("battery"));
                p.setPrice(rs.getInt("price"));
                p.setDate(rs.getDate("date"));
                list.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public List<Phone> filterByBrand(String brand) {
        List<Phone> list = new ArrayList<>();
        String sql = "select * from Phone where brand = ?";
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement prep = connection.prepareStatement(sql)) {
            prep.setString(1, brand);
            ResultSet rs = prep.executeQuery();
            while (rs.next()) {
                Phone p = new Phone();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setBrand(rs.getString("brand"));
                p.setModel(rs.getString("model"));
                p.setBattery(rs.getInt("battery"));
                p.setPrice(rs.getInt("price"));
                p.setDate(rs.getDate("date"));
                list.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public void updatePrice(int id, int price) {
        String sql = "update Phone set price = ? where id = ?";
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement prep = connection.prepareStatement(sql)) {
            prep.setInt(1, price);
            prep.setInt(2, id);
            int affected = prep.executeUpdate();
            if (affected > 0) {
                System.out.println("Updated price for id=" + id + " to " + price);
            } else {
                System.out.println("No phone found with id=" + id);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Phone> displayStartingWith(char letter) {
        List<Phone> list = new ArrayList<>();
        String sql = "select * from Phone where name LIKE ?";
        try (Connection connection = jdbcConnection.getConnection();
             PreparedStatement prep = connection.prepareStatement(sql)) {
            prep.setString(1, letter + "%");
            ResultSet rs = prep.executeQuery();
            while (rs.next()) {
                Phone p = new Phone();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setBrand(rs.getString("brand"));
                p.setModel(rs.getString("model"));
                p.setBattery(rs.getInt("battery"));
                p.setPrice(rs.getInt("price"));
                p.setDate(rs.getDate("date"));
                list.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}
