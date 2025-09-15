// clear bit
public class clear {
    public static void main(String[] args) {
        int n = 5;
        int pos = 2;
        int bitmask = 1 << pos;
        int notbit = ~(bitmask);
        int newnumber = notbit & n;
        System.out.println(newnumber);
    }
}
