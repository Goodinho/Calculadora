import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        String aux = "!";

        System.out.println("[#] Para sair!");
        for (int i = 0 ; !aux.equals("#") ; i++  ) {
            System.out.print("Primeiro valor: ");
            double valor1 = entrada.nextDouble();

            System.out.print("Selecione a operação: [+, -, x, ^, /, %] ou # para sair: ");
            String operacao = entrada.next();
            aux = operacao;

            System.out.print("Segundo valor: ");
            double valor2 = entrada.nextDouble();

            double resultado = Calculadora.calculando(operacao, valor1, valor2);
            System.out.println(resultado);

        }

    }
}
