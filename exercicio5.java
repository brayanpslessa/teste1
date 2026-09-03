import java.io.IOException;

public class exercicio5 {
   
    public static void main(String[] args) throws IOException {
        String largura, altura, area, perimetro;

        largura = "5";
        altura = "10";
        area = Integer.toString(Integer.parseInt(largura) * Integer.parseInt(altura));
        perimetro = Integer.toString(2 * (Integer.parseInt(largura) + Integer.parseInt(altura)));

        System.out.println("Largura: " + largura);
        System.out.println("Altura: " + altura);
        System.out.println("Área: " + area);
        System.out.println("Perímetro: " + perimetro);

    }

}
