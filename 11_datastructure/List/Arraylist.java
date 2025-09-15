import java.util.ArrayList;
import java.util.Collections;

public class Arraylist {

    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("bmw");
        cars.add("volvo");
        cars.add("khyber");

        // cars.get(1);
        // cars.set(0, "corolla");
        // cars.remove("khyber");
        // System.out.println(cars);
        // for (int i = 0; i < cars.size(); i++) {
        // System.out.println(cars.get(i));
        // }
        // for each loop
        // for (String i : cars) {
        // System.out.println(i);
        // }

        ArrayList<Integer> myNumbers = new ArrayList<Integer>();
        myNumbers.add(33);
        myNumbers.add(15);
        myNumbers.add(20);
        myNumbers.add(34);
        myNumbers.add(8);
        myNumbers.add(12);

        Collections.sort(myNumbers);
        for (int i : myNumbers) {
            System.out.println(i);
        }

    }
}