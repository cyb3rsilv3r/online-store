package com.pluralsight;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class OnlineStore {
    public static void main(String[] args) {

        ArrayList<Product> inventory = new ArrayList<>();

        try {
            File file = new File("products.csv");
            Scanner scanner = new Scanner(file);

            scanner.nextLine(); // skip header row

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                String[] parts = line.split("\\|");

                String sku = parts[0];
                String name = parts[1];
                double price = Double.parseDouble(parts[2]);
                String department = parts[3];

                Product newProduct = new Product(sku, name, price, department);

                inventory.add(newProduct);
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error: could not read products.csv");
        }
        System.out.println("               =============[PRODUCT LIST]============");
        //add loop to print each product on its own line for better visibility
        for (Product product : inventory) {
            System.out.println(product);
        }


    }
}