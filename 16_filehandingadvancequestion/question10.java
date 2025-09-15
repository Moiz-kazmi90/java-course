// QUESTION 10:
//  Write code that asks the user for an itemCode and prints the total of the quantity of that item purchased by any of the customer.

import java.io.File;
import java.util.Scanner;

public class question10 {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in); // For user input
        System.out.print("Enter the ItemCode (e.g., Product A): ");
        String itemCode = inputScanner.nextLine().trim();

        int totalQuantity = 0;

        try {
            // Update the path to your file
            String path = "C:\\Users\\Hp\\Desktop\\java course\\16_filehandingadvancequestion\\javafile.txt";

            File file = new File(path);
            Scanner fileScanner = new Scanner(file);

            // Skip header line
            if (fileScanner.hasNextLine()) {
                fileScanner.nextLine();
            }

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] fields = line.split("\t");

                if (fields.length == 6) {
                    String product = fields[3].trim(); // Product name
                    int quantity = Integer.parseInt(fields[4].trim());

                    if (product.equalsIgnoreCase(itemCode)) {
                        totalQuantity += quantity;
                    }
                }
            }

            fileScanner.close();
            System.out.println("✅ Total quantity purchased for \"" + itemCode + "\": " + totalQuantity);

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }

        inputScanner.close();
    }
}
