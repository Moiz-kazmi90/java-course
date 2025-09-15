// QUESTION 5:
// How to close the file if it was opened other wise print the message "File was not opened".

// ********** C L O S E         B  O O K *************

import java.io.File;
import java.util.Scanner;

public class question5 {
    public static void main(String[] args) {
        Scanner reader = null; // Declare outside try block

        try {
            String path = "C:\\Users\\Hp\\Desktop\\java course\\16_filehandingadvancequestion\\javafile.txt";
            File myfile = new File(path);
            reader = new Scanner(myfile);

            // Assuming you want to read the file
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            System.out.println("End of the file is reached");
        } catch (Exception e) {
            System.out.println("file not found");
        } finally {
            if (reader != null) {
                reader.close();
                System.out.println("******** Close Book ********");
            }
        }
    }
}
