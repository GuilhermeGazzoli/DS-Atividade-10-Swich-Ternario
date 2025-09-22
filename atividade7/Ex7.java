package atividade7;

import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o preço do produto: ");
        double preco = sc.nextDouble();
        System.out.print("Digite o código de desconto (1=10%, 2=20%, 3=30%): ");
        int cod = sc.nextInt();
        
        switch(cod) {
            case 1: preco *= 0.9; break;  // 10%
            case 2: preco *= 0.8; break;  // 20%
            case 3: preco *= 0.7; break;  // 30%
            default: System.out.println("Código inválido");
        }
        
        System.out.println("Preço final: " + preco);
    }
}