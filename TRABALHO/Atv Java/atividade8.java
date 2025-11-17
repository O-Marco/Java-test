import java.util.Scanner;
public class atividade8{
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        int contMaior = 0; //contador de maiores de idade

        for (int i = 1; i <= 20; i++) {//20 pessoas
            System.out.print("Digite a idade da " + i + "ª pessoa: ");
            int idade = entrada.nextInt();

            //verifica se a idade é mais de 18 anos.
            if (idade >= 18) {
                contMaior++; //soma 1 no contador
            }
        }
        System.out.println("Quantidade de pessoas maiores de idade: " + contMaior);
        entrada.close();
    }
}