package reflection;

import java.util.function.Consumer;

public class Worker {

    private final Consumer<String> out;

    public Worker(Consumer<String> out) {
        this.out = out;
    }

    public String publicMethod1(String name) {
        out.accept("Public method 1: " + name);
        return "Public method 1: " + name;
    }

    public double publicMethod2(int number, double value) {
        out.accept("Public method 2: " + number + ", " + value);
        return number;
    }

    @Repeat(count = 2)
    protected void protectedMethod1(String text) {
        out.accept("Protected method 1: " + text);
    }

    @Repeat(count = 3)
    protected void protectedMethod2(int number, boolean flag) {
        out.accept("Protected method 2: " + number + ", " + flag);
    }

    @Repeat(count = 2)
    private void privateMethod1(int number, String text, double value) {
        out.accept("Private method 1: " + number + ", " + text + ", " + value);
    }

    @Repeat(count = 4)
    private String privateMethod2(boolean flag) {
        out.accept("Private method 2: " + flag);
        return "Result";
    }

    @Repeat(count = 2)
    private void privateMethod3(byte[] arr) {
        out.accept("Private method 3 " + arr[5]);
    }

    @Repeat(count = 1)
    private void privateMethod4() {
        out.accept("Private method 4");
    }
}