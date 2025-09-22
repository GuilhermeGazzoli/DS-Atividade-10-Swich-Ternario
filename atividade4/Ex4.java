package atividade4;

import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma nota de A a F: ");
        char nota = sc.next().toUpperCase().charAt(0);
        
        switch(nota) {
            case 'A': System.out.println("Excelente"); break;
            case 'B': System.out.println("Bom"); break;
            case 'C': System.out.println("Regular"); break;
            case 'D': System.out.println("Ruim"); break;
            case 'E': System.out.println("Muito ruim"); break;
            case 'F': System.out.println("Reprovado"); break;
            default: System.out.println("Nota inválida");
        }
    }
}