import java.util.ArrayList;
import java.util.Scanner;

public class Contabancaria {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> extrato = new ArrayList<>();
        double saldo = 0.0;
        int opcao;

        do {
            System.out.println("1. Depositar");
            System.out.println("2. Sacar");
            System.out.println("3. Ver Extrato");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    saldo = depositar(sc, saldo, extrato);
                    break;

                case 2:
                    saldo = sacar(sc, saldo, extrato);
                    break;

                case 3:
                    mostrarExtrato(saldo, extrato);
                    break;

                case 4:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 4);

        sc.close();
    }

    // Método para depósito
    public static double depositar(Scanner sc, double saldo, ArrayList<Double> extrato) {
        System.out.println("--------------------------------");
        System.out.print("Digite o valor a depositar: ");
        double deposito = sc.nextDouble();

        saldo += deposito;
        extrato.add(deposito);

        System.out.println("Depósito realizado com sucesso!");
        System.out.println("--------------------------------");

        return saldo;
    }

    // Método para saque
    public static double sacar(Scanner sc, double saldo, ArrayList<Double> extrato) {
        System.out.println("--------------------------------");
        System.out.print("Digite o valor a sacar: ");
        double saque = sc.nextDouble();

        if (saque > saldo) {
            System.out.println("Saldo insuficiente!");
        } else {
            saldo -= saque;
            extrato.add(-saque);
            System.out.println("Saque realizado com sucesso!");
        }

        System.out.println("--------------------------------");

        return saldo;
    }

    // Método para mostrar extrato
    public static void mostrarExtrato(double saldo, ArrayList<Double> extrato) {
        System.out.println("--------------------------------");
        System.out.println("Extrato:");

        for (double transacao : extrato) {
            if (transacao > 0) {
                System.out.println("Depósito: " + transacao);
            } else {
                System.out.println("Saque: " + (-transacao));
            }
        }

        System.out.println("Saldo atual: " + saldo);
        System.out.println("--------------------------------");
    }
}