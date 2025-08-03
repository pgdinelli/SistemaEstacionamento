package model;


import entities.Veiculo;
import entities.Estacionamento;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sistema {
    Scanner sc = new Scanner(System.in);

    List<Veiculo> veiculosList = new ArrayList<>();

    public void cadastrarVeiculos(){;
        System.out.print("Placa: ");
        String placa = sc.nextLine();
        System.out.print("Modelo: ");
        String modelo = sc.nextLine();
        System.out.print("Cor: ");
        String cor = sc.nextLine();

        Veiculo veiculo = new Veiculo(placa, cor, modelo);
        veiculosList.add(veiculo);

        System.out.println("Veículo cadastrado com sucesso!");
    }

    public void removerVeiculos(){
        System.out.print("Informe a placa do veículo a ser removido: ");
        String placaRemover = sc.nextLine();
        Veiculo v = veiculosList.stream().filter(veiculo -> veiculo.getPlaca().equals(placaRemover)).findFirst().orElse(null);

        if (v == null){
            System.out.println("Veículo não encontrado ou já foi removido.");
        } else {
            veiculosList.remove(v);
            calcularPreco();
            System.out.println("Veículo removido com sucesso.");
        }

    }

    public void listarVeiculos(){
        for (Veiculo v : veiculosList){
            System.out.println("Veículo:\nPlaca - " + v.getPlaca() + "\nModelo - " + v.getModelo() + "\nCor - " + v.getCor());
        }
    }

    public void calcularPreco(){
        System.out.print("Informe o preço fixo: ");
        double precoInicial = sc.nextDouble();
        System.out.print("Informe o valor cobrado por hora: ");
        double precoPorHora = sc.nextDouble();
        System.out.print("Informe quantas horas o veículo ficou estacionado: ");
        int horas = sc.nextInt();

        Estacionamento estacionamento = new Estacionamento(precoInicial, precoPorHora, horas);

        double total = estacionamento.getprecoPorHora() * estacionamento.getHoras() + estacionamento.getPrecoInicial();
        System.out.printf("Total: %.2f\n", total);
    }
}
