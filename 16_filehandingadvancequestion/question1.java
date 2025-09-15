// QUESTION 1:
// Write steps that are required to open a text file to read data from the file

import java.io.File;
import java.util.Scanner;

public class question1 {
    public static void main(String[] args) {
        try {
            String path = "C:\\Users\\Hp\\Desktop\\java course\\16_filehandingadvancequestion\\javafile.txt";
            File myfile = new File(path);
            Scanner reader = new Scanner(myfile);
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("file not found");
        }
    }
}