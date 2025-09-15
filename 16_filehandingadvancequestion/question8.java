// QUESTION 8:
// Suppose that each splitted line contains following SIX  fields

//     ItemCode    ItemDescription    UnitPrice        Quantity         Date        SalesPersonID

// Write code that prints the amount that the buyer has to pay for the item described in the line.

import java.io.File;

import java.util.Scanner;

public class question8 {

    public static void main(String[] args) {
        try {
            String path = "C:\\Users\\Hp\\Desktop\\java course\\16_filehandingadvancequestion\\javafile.txt";
            File file = new File(path);
            Scanner reader = new Scanner(file);
            if (reader.hasNextLine()) {
                reader.nextLine();
            }
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] field = line.split("\t");
                if (field.length == 6) {
                    String Product = field[3];
                    int quantity = Integer.parseInt(field[4]);
                    double price = Double.parseDouble(field[5]);
                    double totalPrice = quantity * price;

                    System.out.println("product :-  " + Product);
                    System.out.println("Quantity :- " + quantity);
                    System.out.println("unit Price : Rs. " + price);
                    System.out.println("Amount to Pay: Rs." + totalPrice);
                    System.out.println("---------------------------");
                } else {
                    System.out.println("skipped Line : -" + line);
                }

            }
            reader.close();

        } catch (Exception e) {
            System.out.println("file not found");
        }

    }
}
