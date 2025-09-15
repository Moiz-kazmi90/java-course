// QUESTION 9:
// Write a loop to read each line from the file and print the total of all the items purchased.

import java.io.File;
import java.util.Scanner;

public class question9 {
    public static void main(String[] args) {
        double totalAmount = 0.0;

        try {
            // Replace with the correct path to your file
            String path = "C:\\Users\\Hp\\Desktop\\java course\\16_filehandingadvancequestion\\javafile.txt";
            File file = new File(path);
            Scanner reader = new Scanner(file);

            // Skip the header line
            if (reader.hasNextLine()) {
                reader.nextLine();
            }

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] fields = line.split("\t");

                // Ensure there are 6 fields
                if (fields.length == 6) {
                    int quantity = Integer.parseInt(fields[4]);
                    double unitPrice = Double.parseDouble(fields[5]);
                    double amount = quantity * unitPrice;
                    totalAmount += amount;
                } else {
                    System.out.println("Skipping invalid line: " + line);
                }
            }

            reader.close();

            // Print total
            System.out.println("✅ Total Amount of All Items Purchased: Rs. " + totalAmount);

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
