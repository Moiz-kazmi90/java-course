public class Array {

    public Array(int[] arr) {
        // TODO Auto-generated constructor stub
    }

    public static void main(String[] args) {

        // int[] myArray = new int[5];
        // myArray[0] = 98;
        // myArray[1] = 8;
        // myArray[2] = 20;
        // myArray[3] = 10;
        // myArray[4] = 9;
        int[] myArray = { 12, 13, 14, 15, 16, 19, 16, 17 };

        // System.out.println(myArray[0]);
        // System.out.println(myArray[1]);
        // System.out.println(myArray[2]);
        // System.out.println(myArray[3]);
        // System.out.println(myArray[4]);
        // array traversal
        int index = 0;
        while (index < myArray.length) {
            System.out.println(myArray[index]);
            index++;
        }

    }
}