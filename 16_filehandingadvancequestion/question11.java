import java.io.File;
import java.util.*;

public class question11 {
    public static void main(String[] args) {
        try {
            File data = new File("javafile.txt");
            Scanner reader = new Scanner(data);
            List<String> products = new ArrayList<>();

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] fields = line.split("\t");
                if (fields.length == 6) {
                    String product = fields[3];
                    products.add(product);
                } else {
                    System.out.println(" skipped line :- " + line);
                }

                Collections.sort(products);
                System.out.println("sorted product wise");
                for (String p : products) {
                    System.out.println(p);
                }
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("File not found or error occurred.");
        }
    }
}

/*
 * import java.io.File;
 * import java.util.*;
 * 
 * public class RegionSorter {
 * public static void main(String[] args) {
 * try {
 * File path = new File("javafile.txt");
 * Scanner line = new Scanner(path);
 * List<String> regions = new ArrayList<>();
 * 
 * while (line.hasNextLine()) {
 * String data = line.nextLine();
 * String[] field = data.split("\t");
 * if (field.length == 6) {
 * String region = field[1]; // region field
 * regions.add(region);
 * } else {
 * System.out.println("Skipped line :- " + data);
 * }
 * }
 * 
 * line.close();
 * 
 * // Sort the regions
 * Collections.sort(regions);
 * 
 * // Print sorted regions
 * System.out.println("Sorted Regions:");
 * for (String r : regions) {
 * System.out.println(r);
 * }
 * 
 * } catch (Exception e) {
 * System.out.println("File is not found");
 * }
 * }
 * }
 * 
 */