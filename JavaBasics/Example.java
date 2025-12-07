class C extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("I am Tread C");
        }
    }
}

class D extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("I am Thread  D");
        }
    }
}

public class Example {
    public static void main(String[] args) {
        C t1 = new C();
        D t2 = new D();

        t1.start();
        t2.start();
    }
}