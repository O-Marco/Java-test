import java.util.Scanner;
public class atividade12{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contadorPares = 0; //vai contar quantos números são pares

        for (int i = 1; i <= 20; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int numero = sc.nextInt();

            //verifica se é par
            if (numero % 2 == 0) {
                contadorPares++;
            }
        }
        System.out.println("Quantidade de números pares: " + contadorPares);
        sc.close();
    }
}
