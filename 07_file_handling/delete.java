import java.io.File;

public class delete {
    public static void main(String[] args) {
        try {
            File myobj = new File("filename.txt");
            if (myobj.delete()) {
                System.out.println("filed deleted successfully");
            } else {
                System.out.println("filed deleted successfully");
            }
        } catch (Exception e) {
            System.out.println("something went wrong");

        }

    }
}
