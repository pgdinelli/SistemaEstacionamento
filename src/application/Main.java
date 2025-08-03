package application;

import model.Sistema;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Sistema sistema = new Sistema();
        System.out.println("Olá, seja bem vindo ao sistema de gerenciamento do estacionamento!");
        System.out.println("Escolha uma das opções abaixo para continuar:");

        int option = -1;
        while (option != 0) {
            System.out.println("1 - Cadastrar veículo.\n2 - Remover veículo.\n3 - Listar veículos.\n4 - Calcular preço.\n0 - Encerrar.");
            option = sc.nextInt();
            switch (option) {
                case 1:
                    sistema.cadastrarVeiculos();
                    break;
                case 2:
                    sistema.removerVeiculos();
                    break;
                case 3:
                    sistema.listarVeiculos();
                    break;
                case 4:
                    sistema.calcularPreco();
                    break;
                default:
                    System.out.println("Programa encerrado.");
            }
        }
    }
}