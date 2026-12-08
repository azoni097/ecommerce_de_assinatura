package com.aula14denovembro.faturamento;

import java.util.Scanner;

public class Faturamento {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Quantas assinaturas deseja registrar?");
        int quantidade = scanner.nextInt();
        
        int contador = 1;
        double faturamento = 0;

        while(contador <= quantidade){
            System.out.println("Digite o valor da assinatura" + contador + ":");
            double valor = scanner.nextDouble();

            faturamento += valor;
            contador++;
        }

        System.out.println("\nFaturamento total: R$" + faturamento);
        scanner.close();
    }
}
