import java.io.FileWriter;

public class write {

    public static void main(String[] args) {
        try {
            FileWriter myobj = new FileWriter("filename.txt");
            myobj.write("my java programming skill is improve day by day");
            myobj.close();
            System.out.println("file is write successfully");
        } catch (Exception e) {
            System.out.println("something went wrong");

        }
    }
}