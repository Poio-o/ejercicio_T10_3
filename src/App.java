import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Integer> num = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            System.out.print("Introduce un número (" + (i + 1) + "): ");
            num.add(Integer.valueOf(System.console().readLine()));
        }
        num.sort(null);
        System.out.println(num);
    }
}
