import java.io.IOException;

public class exercicio7 {
   
    public static void main(String[] args) throws IOException {
        String nomeproduto, precounitario, quantidadecomprada, totalcompra;
        nomeproduto = "Arroz";
        precounitario = "R$ 4.50";
        quantidadecomprada = "3";
        totalcompra = Double.toString(Double.parseDouble(precounitario.replace("R$ ", "")) * Integer.parseInt(quantidadecomprada));

        System.out.println("Nome do produto: " + nomeproduto);
        System.out.println("Preço unitário: " + precounitario);
        System.out.println("Quantidade comprada: " + quantidadecomprada);
        System.out.println("Total da compra: " + totalcompra);
    }

}