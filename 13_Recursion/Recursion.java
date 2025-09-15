class Recursion {
    public static void main(String[] args) {
        Recursion rec = new Recursion();
        int a = rec.sum(3);
        System.out.println("sum of n natural number:- " + a);
    }

    int sum(int b) {
        if (b > 0) {
            return b = b + sum(b - 1);
        } else {
            return 0;
        }
    }
}
