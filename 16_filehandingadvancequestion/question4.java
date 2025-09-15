// QUESTION 4:
// How to keep on reading one line from the opened file and print each line. When all line are read, prints the message "END OF THE FILE HAS REACHED"

import java.io.File;
import java.util.Scanner;

public class question4 {
    public static void main(String[] args) {
        try {
            String path = "C:\\Users\\Hp\\Desktop\\java course\\16_filehandingadvancequestion\\javafile.txt";
            File myfile = new File(path);
            Scanner reader = new Scanner(myfile);
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }
            System.out.println("End of the file is reached");
            reader.close();
        } catch (Exception e) {
            System.out.println("file not found");
        }
    }
}