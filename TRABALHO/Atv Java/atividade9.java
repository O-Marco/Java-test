import java.util.Scanner;
public class atividade9{
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);

        String nomeMaisNovo = ""; //guarda o nome do mais novo
        int idadeMaisNova = Integer.MAX_VALUE; 
        //começa com o maior valor.

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o nome da " + i + "ª pessoa: ");
            String nome = entrada.nextLine();

            System.out.print("Digite a idade da " + i + "ª pessoa: ");
            int idade = entrada.nextInt();
            entrada.nextLine();

            //verifica se essa idade é menor que a mais nova encontrada
            if (idade < idadeMaisNova) {
                idadeMaisNova = idade; //atualiza a menor idade
                nomeMaisNovo = nome;   //guarda o nome
            }
        }
        System.out.println("A pessoa mais nova é: " + nomeMaisNovo + " com " + idadeMaisNova + " anos.");
        entrada.close();
    }
}
