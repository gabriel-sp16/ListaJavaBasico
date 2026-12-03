package JavaBasico;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner entradadDeDados = new Scanner(System.in);
        String nome;
        int idade;
        double nota;
        boolean matriculado;
        System.out.println("Digite o nome do aluno: ");
        nome = entradadDeDados.nextLine();

        System.out.println("Digite a idade do aluno: ");
        idade = entradadDeDados.nextInt();

        System.out.println("Digite a nota do aluano: ");
        nota = entradadDeDados.nextDouble();

        System.out.println("Digite se o aluno esta matriculado: ");
        matriculado = entradadDeDados.nextBoolean();

        if (matriculado) {
            System.out.println("esta matriculado");
        } else {
            System.out.println("nao esta matriculado");
        }
    }
}
