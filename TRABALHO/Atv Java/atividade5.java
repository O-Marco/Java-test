import java.util.Scanner;
public class atividade5{
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        int soma = 0; //variável que vai guardar a soma.
        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int numero = entrada.nextInt(); //lê o número digitado.
            soma = soma + numero; //soma os números.
        }
        System.out.println("A soma dos 10 números é: " + soma);

        entrada.close();
    }
}