package org.example;

import java.util.Objects;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Soma soma = new Soma();
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Calculadora ===");

        System.out.println("Escolha a operação:");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");

        System.out.print("Digite a opção: ");
        int opcao = scanner.nextInt();

        System.out.print("Digite o primeiro número: ");
        double a = scanner.nextDouble();

        System.out.print("Digite o segundo número: ");
        double b = scanner.nextDouble();

        double resultado = 0;

        switch (opcao) {
            case 1:
                resultado = soma.soma(a, b);
                break;

            case 2:
                resultado = Subtracao.subtracao(a, b);
                break;

            case 3:
                resultado = Multiplicacao.multiplicacao(a, b);
                break;

            case 4:
                resultado = Divisao.divisao(a, b);
                break;

            default:
                System.out.println("Opção inválida!");
                scanner.close();
                return;
        }

        System.out.println("Resultado: " + resultado);

        scanner.close();
    }
}
