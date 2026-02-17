package org.example.UserInterface;

import org.example.Configuration.SpringConfiguration;
import org.example.Service.ServiceInterface;
import org.example.entity.Phone;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.Date;
import java.util.Scanner;

public class userInterface {

    private ServiceInterface service;

    public userInterface(ServiceInterface service) {
        this.service = service;
    }

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(SpringConfiguration.class);

        userInterface ui = context.getBean(userInterface.class);


        ServiceInterface service = ui.service;

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("Phone Management");
            System.out.println("1. Add Phone");
            System.out.println("2. Display Phones");
            System.out.println("3. Sort Price Asc");
            System.out.println("4. Sort Price Desc");
            System.out.println("5. Sort Brand");
            System.out.println("6. Sort Model Desc");
            System.out.println("7. Filter by Brand");
            System.out.println("8. Remove Phone");
            System.out.println("9. Update Price");
            System.out.println("10. Display Starting With");
            System.out.println("0. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Enter id");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter name");
                    String name = sc.nextLine();

                    System.out.println("Enter brand");
                    String brand = sc.nextLine();

                    System.out.println("Enter model");
                    String model = sc.nextLine();

                    System.out.println("Enter battery");
                    int battery = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter price");
                    int price = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter date (yyyy-mm-dd)");
                    Date date = Date.valueOf(sc.next());
                    sc.nextLine();

                    Phone p = new Phone(id, name, brand, model, battery, price, date);
                    service.addPhone(p);
                    break;

                case 2:
                    service.displayPhones();
                    break;

                case 3:
                    service.SortByPrice().forEach(System.out::println);
                    break;

                case 4:
                    service.SortByPriceDesc().forEach(System.out::println);
                    break;

                case 5:
                    service.SortByBrand().forEach(System.out::println);
                    break;

                case 6:
                    service.SortByModelDesc().forEach(System.out::println);
                    break;

                case 7:
                    System.out.println("Enter brand");
                    String b = sc.nextLine();
                    service.filterByBrand(b)
                            .forEach(System.out::println);
                    break;

                case 8:
                    System.out.println("Enter id");
                    service.removePhone(sc.nextInt());
                    sc.nextLine();
                    break;

                case 9:
                    System.out.println("Enter id");
                    int upId = sc.nextInt();
                    System.out.println("Enter price");
                    int newPrice = sc.nextInt();
                    sc.nextLine();
                    service.updatePrice(upId, newPrice);
                    break;

                case 10:
                    System.out.println("Enter starting letter");
                    char letter = sc.nextLine().charAt(0);
                    service.displayStartingWith(letter)
                            .forEach(System.out::println);
                    break;

                case 0:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }

            System.out.println();
        }
    }
}