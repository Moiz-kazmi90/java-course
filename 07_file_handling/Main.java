import java.io.File;

public class Main {
    public static void main(String[] args) {
        try {
            File create = new File("filename.txt");
            if (create.createNewFile()) {
                System.out.println("file created : " + create);
            } else {
                System.out.println("file is not created : " + create);
            }
        } catch (Exception e) {
            System.out.println("SOMETHING WENT WRONG");

        }

    }

}
