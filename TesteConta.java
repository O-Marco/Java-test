class Conta implements Comparable<Conta> { //permitir comparação entre objetos
    private double saldo; //atributo

    public Conta(double saldo) { //recebe o saldo inicial
        this.saldo = saldo;
    }

    public double getSaldo() {//acessar o saldo
        return saldo;
    }

    @Override
    public String toString() {
        return "Conta{ saldo = " + saldo + " }";
    }

    @Override
    public int compareTo(Conta outra) {
        if (this.saldo < outra.saldo) return -1;
        else if (this.saldo > outra.saldo) return 1;
        else return 0;
    }
}

public class TesteConta {
    public static void main(String[] args) {
        // Criando um array fixo (tamanho definido) com várias contas
        Conta[] contas = {
            new Conta(1000.0),
            new Conta(500.0),
            new Conta(30.0),
            new Conta(459.0)
        };

        System.out.println("Antes da ordenação:");
        for (Conta c : contas) {
            System.out.println(c);
        }

        //compareTo() para saber qual conta tem saldo maior/menor
        for (int i = 0; i < contas.length - 1; i++) {
            for (int j = 0; j < contas.length - 1 - i; j++) {
                //Se a conta atual for maior que a próxima, troca de posição
                if (contas[j].compareTo(contas[j + 1]) > 0) {
                    Conta temp = contas[j];
                    contas[j] = contas[j + 1];
                    contas[j + 1] = temp;
                }
            }
        }

        //exibir a lista de contas
        System.out.println("\nDepois da ordenação:");
        for (Conta c : contas) {
            System.out.println(c);
        }
    }
}
