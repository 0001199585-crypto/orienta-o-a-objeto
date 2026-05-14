package Exercicio2_Sistema_de_Compra_Online;

class CompraOnline {

    String nome;
    String cpf;
    String endereco;
    String formaPagamento;

    double valorCompra;
    double frete;
    double total;

    boolean cartaoAprovado;

    void calcularFrete() {

        if (valorCompra > 500) {

            frete = 0;
            System.out.println("Frete grátis!");

        } else {

            frete = 25;
            System.out.println("Frete de R$25 adicionado.");
        }

        total = valorCompra + frete;
    }

    void finalizarCompra() {

        if (!cartaoAprovado) {

            System.out.println("Pagamento não autorizado.");
            System.out.println("Pedido encerrado.");

        } else {

            int numeroPedido = (int)(Math.random() * 10000);

            System.out.println("Número do pedido: " + numeroPedido);
            System.out.println("Compra registrada.");
            System.out.println("Confirmação enviada.");
            System.out.println("Compra realizada com sucesso.");
        }
    }
}

