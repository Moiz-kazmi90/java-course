
// QUESTION 7:
// Write a loop that prints all the fields extracted from the line.
import java.io.File;
import java.util.Scanner;

public class question7 {
    public static void main(String[] args) {
        try {
            String path = "C:\\Users\\Hp\\Desktop\\java course\\16_filehandingadvancequestion\\javafile.txt";
            File file = new File(path); // Replace

            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] fields = line.split("\t");
                for (int i = 0; i < fields.length; i++) {
                    System.out.println("field" + (i + 1) + ":" + fields[i]);
                }
                System.out.println("______End line______");

            }
            reader.close();

        } catch (Exception e) {
            System.out.println("File not found or error reading file.");
        }
    }
}
