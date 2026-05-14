package Execicio1_Sistema_de_Controle_de_biblioteca_escolar;

import java.util.Scanner;

public class ex_001 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca();

        System.out.println("=== SISTEMA DE BIBLIOTECA ===");

        System.out.print("A matrícula existe? (true/false): ");
        biblioteca.matriculaExiste = sc.nextBoolean();

        if (!biblioteca.matriculaExiste) {
            biblioteca.realizarEmprestimo();
            sc.close();
            return;
        }

        System.out.print("Possui multa? (true/false): ");
        biblioteca.possuiMulta = sc.nextBoolean();

        if (biblioteca.possuiMulta) {
            biblioteca.realizarEmprestimo();
            sc.close();
            return;
        }

        System.out.print("Quantidade de livros emprestados: ");
        biblioteca.livrosEmprestados = sc.nextInt();

        if (biblioteca.livrosEmprestados >= 3) {
            biblioteca.realizarEmprestimo();
            sc.close();
            return;
        }

        sc.nextLine();

        System.out.print("Digite o código do livro: ");
        biblioteca.codigoLivro = sc.nextLine();

        System.out.print("Livro disponível? (true/false): ");
        biblioteca.livroDisponivel = sc.nextBoolean();

        biblioteca.realizarEmprestimo();

        sc.close();
    }
}
