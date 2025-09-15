// QUESTION 2:
// How to determine if the file is not opened?

import java.io.File;
import java.util.Scanner;

public class question2 {
    public static void main(String[] args) {
        try {
            String path = "C:\\Users\\Hp\\Desktop\\java course\\16_filehandingadvancequestion\\javafile.txt";
            File myfile = new File(path);
            Scanner reader = new Scanner(myfile);
            System.out.println("successfully file is opened");
            reader.close();
        } catch (Exception e) {
            System.out.println("file is not opened");
        }
    }
}
