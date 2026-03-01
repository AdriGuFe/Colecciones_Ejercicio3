import java.util.ArrayList;
import java.util.Collections;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduce 10 numeros enteros: ");
        ArrayList<Integer> numeros = new ArrayList<Integer>();
        for (int i = 0; i < 10; i++) {
            numeros.add(Integer.parseInt(System.console().readLine()));
        }

        Collections.sort(numeros);
        System.out.println(numeros);
    }
}
