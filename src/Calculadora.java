public class Calculadora {


  public static double calculando (String operacao, double valor1, double valor2){

      switch (operacao){
          case "x": return valor1 * valor2;
          case "-": return valor1 - valor2;
          case "+": return valor1 + valor2;
          case "/": return valor1 / valor2;
          case "%": return valor1 % valor2;
          case "^": return Math.pow(valor1, valor2);
          default:
              System.out.println("Operação Inválida");
              return 0;
      }
    }
}