import java.io.File;
import java.util.Scanner;

public class read {
    public static void main(String[] args) {
        try {
            File myobj = new File("filename.txt");
            Scanner input = new Scanner(myobj);
            while (input.hasNextLine()) {
                String data = input.nextLine();
                System.out.println(data);
            }
        } catch (Exception e) {
            System.out.println("something went wrong");
        }

    }
}

/*
 * public class read {
 * 
 * public static void main(String[] args) {
 * try {
 * File myobj = new File("filename.txt");
 * 
 * if (myobj.exists()) {
 * System.out.println("file name : " + myobj.getName());
 * System.out.println("Absolute path : " + myobj.getAbsolutePath());
 * System.out.println("writeable :  " + myobj.canWrite());
 * System.out.println("Readable :  " + myobj.canRead());
 * System.out.println("lenght : " + myobj.length());
 * 
 * }
 * } catch (Exception e) {
 * System.out.println("something went wrong");
 * 
 * }
 * }
 * }
 */