import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class democopyonwriteclass {
    public static void main(String[] args) {
        List<String> fruits = new CopyOnWriteArrayList<String>();
        fruits.add("banana");
        fruits.add("Apple");
        fruits.add("lemon");
        for (String item : fruits) {
            if (item.equals("banana")) {
                fruits.add("strawberry");
            }
        }
        System.out.println(fruits);

    }
}
