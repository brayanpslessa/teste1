import java.io.IOException;

public class exercicio8 {
   
    public static void main(String[] args) throws IOException {
        String nomefuncionario, horastrabalhadas, valorporhora, salariobruto;
        nomefuncionario = "Brayan";
        horastrabalhadas = "270";
        valorporhora = "07.00";
        salariobruto = Double.toString(Double.parseDouble(horastrabalhadas) * Double.parseDouble(valorporhora));

        System.out.println("Nome do funcionário: " + nomefuncionario);
        System.out.println("Horas trabalhadas: " + horastrabalhadas);
        System.out.println("Valor por hora: " + valorporhora);
        System.out.println("Salário bruto: " + salariobruto);
    }

}