package Exercicio2_Sistema_de_Compra_Online;

import java.util.Scanner;

public class EX_002 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CompraOnline compra = new CompraOnline();

        System.out.println("=== SISTEMA DE COMPRA ONLINE ===");

        System.out.print("Nome: ");
        compra.nome = sc.nextLine();

        System.out.print("CPF: ");
        compra.cpf = sc.nextLine();

        System.out.print("Endereço: ");
        compra.endereco = sc.nextLine();

        System.out.print("Forma de pagamento: ");
        compra.formaPagamento = sc.nextLine();

        System.out.print("Valor da compra: ");
        compra.valorCompra = sc.nextDouble();

        compra.calcularFrete();

        System.out.println("Total da compra: R$" + compra.total);

        System.out.print("Cartão aprovado? (true/false): ");
        compra.cartaoAprovado = sc.nextBoolean();

        compra.finalizarCompra();

        sc.close();
    }
}

