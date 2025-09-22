package atividade8;

import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a nota do aluno: ");
        double notaAluno = sc.nextDouble();
        
        String res = (notaAluno >= 6) ? "Aprovado" : "Reprovado";
        System.out.println(res);
    }
}