package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int[] notas = {7, 8, 6, 10, 9};
        double soma = 0;

        for (int nota : notas) {
            soma += nota;
        }

        double media = soma / notas.length;
        int contagemAcimaMedia = 0;

        for (int nota : notas) {
            if (nota > media) {
                contagemAcimaMedia++;
            }
        }

        System.out.println("Media: " + media);
        System.out.println("Quantidade de notas acima da media: " + contagemAcimaMedia);

    }
}