public class ifelse {

    public static void main(String[] args) {
        boolean isMale = true;
        String name = "moiz";
        if (isMale) {
            System.out.println("mr . " + name);
        } else {
            System.out.println("ms . " + name);

        }

        boolean senior = false;
        boolean junior = false;

        if (senior) {
            System.out.println("you are senior");

        } else if (junior) {
            System.out.println("you are junior");

        } else {
            System.out.println("you cannot exist");

        }
    }
}