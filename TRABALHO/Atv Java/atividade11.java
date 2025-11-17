import java.util.Scanner;
public class atividade11 {
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        int contador = 0; // vai contar os números que são maiores que 8.
        for (int i = 1; i <= 20; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int numero = entrada.nextInt();

            // verifica se é maior que 8.
            if (numero > 8) {
                contador++;
            }
        }
        System.out.println("Quantidade de números maiores que 8: " + contador);
        entrada.close();
    }
}