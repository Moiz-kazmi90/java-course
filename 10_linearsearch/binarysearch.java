// binary search
public class binarysearch {

    public static void main(String[] args) {
        int[] arr = { 10, 21, 22, 23, 34, 39, 39, 41, 47, 54, 56, 66, 76, 77, 94, 95 };

        int search = 34;
        int si = 0;
        int li = 15;
        boolean found = false;
        while (si <= li) {
            int mi = (si + li) / 2;
            if (arr[mi] == search) {
                System.out.println("element are found : " + mi);
                found = true;
                break;
            } else if (arr[mi] < search) {
                si = mi + 1;
            } else {
                li = mi - 1;
            }
        }
        if (!found) {
            System.out.println("element are not  found ");

        }
    }
}