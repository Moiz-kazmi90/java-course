import java.util.Arrays;

// sort method
/* 
public class Arraymethod {
    public static void main(String[] args) {
        String[] car = { "bmw", "corolla", "Honda", "Audi" };
        Arrays.sort(car);
        for (String i : car) {
            System.out.println(i);
        }
    }
}
*/
// length method
/* 
public class Arraymethod {
public static void main(String[] args) {
String[] car = { "bmw", "corolla", "Honda", "Audi" };
System.out.println(car.length);
}
}
*/
// compare and equal method
public class Arraymethod {
    public static void main(String[] args) {
        String[] cars = { "Volvo", "BMW", "Tesla" };
        // String[] cars2 = { "Volvo", "BMW", "Tesla" };
        // System.out.println(Arrays.equals(cars, cars2));
        // System.out.println(Arrays.compare(cars, cars2));
        Arrays.fill(cars, "toyota");
        for (String i : cars) {

            System.out.println(i);
        }

    }

}
