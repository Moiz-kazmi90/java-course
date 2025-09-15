import java.util.Stack;

public class Demostack {
    public static void main(String[] args) {
        Stack<Integer> s1 = new Stack<>();
        s1.push(1);
        s1.push(2);
        s1.push(3);
        s1.push(4);
        s1.push(5);
        s1.push(6);
        s1.pop();
        System.out.println(s1);
        System.out.println(s1.peek());
        System.out.println(s1.size());
        // System.out.println(s1.contains(s1));
        System.out.println(s1.isEmpty());
        System.out.println(s1.search(3));

    }
}
