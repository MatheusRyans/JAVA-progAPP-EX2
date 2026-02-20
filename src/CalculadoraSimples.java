import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculadoraSimples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Calculadora (Digite 'EXIT' para sair) ---");
            System.out.print("Digite o primeiro valor ou 'EXIT': ");
            String entrada = sc.next();

            if (entrada.equalsIgnoreCase("EXIT")) {
                break;
            }

            try {
                double num1 = Double.parseDouble(entrada);

                System.out.print("Digite o símbolo (+, -, *, /, **): ");
                String simbolo = sc.next();

                System.out.print("Digite o segundo valor: ");
                double num2 = sc.nextDouble();

                switch (simbolo) {
                    case "+":
                        System.out.println("Resultado: " + (num1 + num2));
                        break;
                    case "-":
                        System.out.println("Resultado: " + (num1 - num2));
                        break;
                    case "*":
                        System.out.println("Resultado: " + (num1 * num2));
                        break;
                    case "/":
                        if (num2 == 0) {
                            System.err.println("Erro: A divisão não pode ser feita (denominador zero).");
                        } else {
                            System.out.println("Resultado: " + (num1 / num2));
                        }
                        break;
                    case "**":
                        System.out.println("Resultado: " + Math.pow(num1, num2));
                        break;
                    default:
                        System.err.println("Impossível realizar a operação (Símbolo inválido).");
                }

            } catch (NumberFormatException | InputMismatchException e) {
                System.err.println("Erro: Entrada inválida. Por favor, use números.");
                sc.nextLine();
            }
        }

        System.out.println("Programa encerrado.");
        sc.close();
    }
}