import java.io.IOException;

public class exercicio2 {
    
    public static void main(String[] args) throws IOException {
        String nomeproduto, precounitario, quantidadeestoque, disponibilidade;
        nomeproduto = "Leite";
        precounitario = "R$ 3.50";
        quantidadeestoque = "60"; 
        disponibilidade = "Em estoque";

        System.out.println("Nome do produto: " + nomeproduto);
        System.out.println("Preço unitário: " + precounitario);
        System.out.println("Quantidade em estoque: " + quantidadeestoque);
        System.out.println("Disponibilidade: " + disponibilidade);

    }
}
