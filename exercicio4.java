import java.io.IOException;

public class exercicio4 {
   
    public static void main(String[] args) throws IOException {
        String nome, idade, idadeapos5anos;
        nome = "Brayan";
        idade = "18";

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);

    idadeapos5anos = Integer.toString(Integer.parseInt(idade) + 5); 

        System.out.println("Idade após 5 anos: " + idadeapos5anos);
    
    }
}
