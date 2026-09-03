import java.io.IOException;

public class exercicio10 {
   
    public static void main(String[] args) throws IOException {
        String nome, classe, personagemativoouinativo;
        int nivel, pontosvida, quantidademoedas;
        nome = "Brayan";
        classe = "Espadachim";
        nivel = 10;
        pontosvida = 100;
        quantidademoedas = 50;
        personagemativoouinativo = "Ativo";

        System.out.println("Estado inicial:");
        System.out.println("Nome: " + nome);
        System.out.println("Classe: " + classe);
        System.out.println("Nível: " + nivel);
        System.out.println("Pontos de vida: " + pontosvida);
        System.out.println("Quantidade de moedas: " + quantidademoedas);
        System.out.println("Status: " + personagemativoouinativo);

        quantidademoedas += 100;
        pontosvida -= 30;
        nivel++;

        System.out.println("\nEstado final:");
        System.out.println("Nome: " + nome);
        System.out.println("Classe: " + classe);
        System.out.println("Nível: " + nivel);
        System.out.println("Pontos de vida: " + pontosvida);
        System.out.println("Quantidade de moedas: " + quantidademoedas);
        System.out.println("Status: " + personagemativoouinativo);
    }

}