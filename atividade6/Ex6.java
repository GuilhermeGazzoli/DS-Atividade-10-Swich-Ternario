package atividade6;

import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();
        
        String msg = (idade >= 18) ? "Maior de idade" : "Menor de idade";
        System.out.println(msg);
    }
}