// QUESTION 3:
// How to read one line from the opened file?

import java.io.File;
import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
        try {
            String path = "C:\\Users\\Hp\\Desktop\\java course\\16_filehandingadvancequestion\\javafile.txt";
            File myfile = new File(path);
            Scanner reader = new Scanner(myfile);
            if (reader.hasNextLine()) {
                String line = reader.nextLine();
                System.out.println("first line" + line);
            } else {
                System.out.println("file is empty");

            }
            reader.close();
        } catch (Exception e) {
            System.out.println("file not found");
        }
    }
}
