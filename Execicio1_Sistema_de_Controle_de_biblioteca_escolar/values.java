package Execicio1_Sistema_de_Controle_de_biblioteca_escolar;

class Biblioteca {

    boolean matriculaExiste;
    boolean possuiMulta;
    int livrosEmprestados;
    boolean livroDisponivel;
    String codigoLivro;

    void realizarEmprestimo() {

        if (!matriculaExiste) {
            System.out.println("Aluno não encontrado.");
            return;
        }

        if (possuiMulta) {
            System.out.println("Empréstimo bloqueado por multa.");
            return;
        }

        if (livrosEmprestados >= 3) {
            System.out.println("Limite de empréstimos atingido.");
            return;
        }

        System.out.println("Código do livro: " + codigoLivro);

        if (!livroDisponivel) {
            System.out.println("Livro indisponível.");
            return;
        }

        System.out.println("Registrando empréstimo...");
        System.out.println("Atualizando estoque...");
        System.out.println("Empréstimo realizado com sucesso.");
    }
}
