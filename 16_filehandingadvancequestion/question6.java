// QUESTION 6:
// Suppose the line that you read from the file contains TAB delimited data; how to convert that line into fields.

import java.io.File;
import java.util.Scanner;

public class question6 {
    public static void main(String[] args) {
        try {
            String path = "C:\\Users\\Hp\\Desktop\\java course\\16_filehandingadvancequestion\\javafile.txt";
            File file = new File(path); // Replace

            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] fields = line.split("\t");
                for (String field : fields) {
                    System.out.println("fields :- " + field);

                }
                System.out.println("____________");

            }
            reader.close();

        } catch (Exception e) {
            System.out.println("File not found or error reading file.");
        }
    }
}
