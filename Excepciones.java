import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            String nombre = br.readLine();
            System.out.println("Nombre capturado:" + nombre);
            int division = 5/0;
        } catch (IOException ex){
            System.out.println(ex.toString());
        } catch (ArithmeticException ar){
            System.out.println("No se puede dividir un número entre cero.");
        }

    }
}
