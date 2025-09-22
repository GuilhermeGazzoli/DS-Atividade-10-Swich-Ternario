package atividade10;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int num = sc.nextInt();
        
        String tipo = (num % 2 == 0) ? "Par" : "Ímpar";
        System.out.println(tipo);
    }
}