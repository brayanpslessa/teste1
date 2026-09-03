import java.io.IOException;

public class exercicio9 {
   
    public static void main(String[] args) throws IOException {
        String celsius, fahrenheit;
        celsius = "25.0";
        fahrenheit = Double.toString((Double.parseDouble(celsius) * 9 / 5) + 32);

        System.out.println("Temperatura em Celsius: " + celsius);
        System.out.println("Temperatura em Fahrenheit: " + fahrenheit);
    }

}