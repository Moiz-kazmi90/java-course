class staticnonstatic {
    int a = 10;
    static int b = 20;

    public static void main(String[] args) {
        staticnonstatic r = new staticnonstatic();
        staticnonstatic.disp();
        r.play();
    }

    static void disp() {
        System.out.println(b);
    }

    void play() {
        System.out.println(a + " " + b);
    }
}

// static void method hamesha static varible use karsakhta hai or class ke
// object ke beghair bhi ban sakhta hai

// void method hamesha static or normal varible use karsakhta hai or class ke
// object ke beghair nahi ban sakhta hai