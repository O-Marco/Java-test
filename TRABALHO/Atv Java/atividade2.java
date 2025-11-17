public class atividade2{
    public static void main(String[] args) {
        
        int soma = 0; //variável para soma
        for (int i = 1; i <= 15; i++) {
            soma = soma + i; //em cada passo, soma recebe ela mesma + o valor de i
        }
        //resultado final da soma
        System.out.println("A soma dos números de 1 a 15 é: " + soma);
    }
}
