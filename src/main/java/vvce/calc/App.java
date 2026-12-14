
package vvce.calc;

public class App {
    public int add(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        App obj = new App();

        System.out.println("Addition = " + obj.add(10, 5));
        System.out.println("Subtraction = " + obj.sub(10, 5));
    }
}

