package com.pluralsight;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class OnlineStore {
    public static void main(String[] args) {

        // inventory list to store all Product objects
        ArrayList<Product> inventory = new ArrayList<>();

        try {
            // open file (MAKE SURE products.csv is in the right folder or this will fail)
            File file = new File("products.csv");
            Scanner scanner = new Scanner(file);

            // skip header row
            // (first line is labels, not actual data)
            scanner.nextLine();

            // loop through file while there are still lines left
            while (scanner.hasNextLine()) {

                // read full line from file
                String line = scanner.nextLine();

                // split line using "|" as delimiter
                // NOTE: need \\| because | is special in regex
                String[] parts = line.split("\\|");

                // grab each piece from the split array
                // everything starts as a String when reading from a file
                String sku = parts[0];
                String name = parts[1];

                // convert String -> double IMMEDIATELY
                // (do NOT store as String first or you'll confuse yourself later)
                double price = Double.parseDouble(parts[2]);

                String department = parts[3];

                // build Product object using CLEANED values (not raw parts[])
                Product newProduct = new Product(sku, name, price, department);

                // add product to inventory list so it doesn't get lost
                inventory.add(newProduct);
            }

            // always close scanner when done (good habit)
            scanner.close();

        } catch (Exception e) {
            // catch error if file not found or parsing fails
            // (prevents program from crashing completely)
            System.out.println("Error: could not read products.csv");
        }

        // header display (purely aesthetic but makes output readable)
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║            product list              ║");
        System.out.println("╠══════════════════════════════════════╣");

        // loop through list and print each product
        // (relies on Product.toString() to format nicely)
        for (Product product : inventory) {
            System.out.println(product);
        }
    }
}