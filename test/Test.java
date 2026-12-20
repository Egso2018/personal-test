import java.util.Random;

public class Test {
    public static void main(String[] args) {
        Random random = new Random();
        int value = random.nextInt(900) + 100;
        System.out.println(value);
    }
}