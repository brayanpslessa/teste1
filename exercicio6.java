import java.io.IOException;

public class exercicio6 {
   
    public static void main(String[] args) throws IOException {
        String nota1, nota2, nota3, media;
        nota1 = "10.0";
        nota2 = "15.0";
        nota3 = "20.0";
        media = Double.toString((Double.parseDouble(nota1)
            + Double.parseDouble(nota2)
            + Double.parseDouble(nota3)) / 3);


        System.out.println("1° Nota: " + nota1);
        System.out.println("2° Nota: " + nota2);
        System.out.println("3° Nota: " + nota3);
        System.out.println("Média: " + media);
    }

}