import java.util.Scanner;
public class atividade6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); //para ler as idades
        int somaIdades = 0; 
    
        for (int i = 1; i <= 20; i++) {
            System.out.print("Digite a idade da " + i + "ª pessoa: ");
            int idade = entrada.nextInt(); //lê a idade digitada.
            somaIdades = somaIdades + idade; //acumula a soma
        }
        System.out.println("A soma das idades das 20 pessoas é: " + somaIdades);
        entrada.close();
    }
}