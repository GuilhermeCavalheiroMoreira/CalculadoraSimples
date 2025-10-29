
package org.example;


import java.util.Scanner;

public class Main {

    public static void main(String[] args){


        System.out.println("Calculadora Simples");

        Scanner input = new Scanner(System.in);
        System.out.println("Digite o primeiro número de 1 a 9");
        int num1 = input.nextInt();

        System.out.println("Digite o segundo número de 1 a 9");
        int num2 = input.nextInt();



        int adicao = num1 + num2;
        int subtracao = num1 - num2;
        int multiplicacao = num1 * num2;
        int divisao = num1 / num2;

        System.out.println("Soma: " + adicao);
        System.out.println("Subtracao: " + subtracao);
        System.out.println("Multiplicacao: " + multiplicacao);
        System.out.println("Divisao: " + divisao);

    }
}
