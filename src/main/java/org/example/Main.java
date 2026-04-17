package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a quantidade de litros: ");
        double litros = scanner.nextDouble();

        System.out.print("Informe o tipo de combustivel (A para Alcool, G para Gasolina): ");
        char tipo = scanner.next().toUpperCase().charAt(0);

        double precoAlcool = 4.50;
        double precoGasolina = 6.00;
        double valorTotal = 0;

        if (tipo == 'A') {
            if (litros <= 20) {
                valorTotal = litros * (precoAlcool - (precoAlcool * 0.03));
            } else {
                valorTotal = litros * (precoAlcool - (precoAlcool * 0.05));
            }
        } else if (tipo == 'G') {
            if (litros <= 20) {
                valorTotal = litros * (precoGasolina - (precoGasolina * 0.04));
            } else {
                valorTotal = litros * (precoGasolina - (precoGasolina * 0.06));
            }
        } else {
            System.out.println("Tipo de combustivel invalido.");
            scanner.close();
            return;
        }

        System.out.printf("Valor a ser pago: R$ %.2f\n", valorTotal);

        scanner.close();

    }
}