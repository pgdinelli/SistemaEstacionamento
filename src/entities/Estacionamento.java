package entities;

public class Estacionamento {
    private String vagas;
    private double precoInicial;
    private double precoFinal;
    private int horas;

    public Estacionamento() {
    }

    public Estacionamento(String vagas, double precoInicial, double precoFinal, int horas) {
        this.vagas = vagas;
        this.precoInicial = precoInicial;
        this.precoFinal = precoFinal;
        this.horas = horas;
    }

    public String getVagas() {
        return vagas;
    }

    public void setVagas(String vagas) {
        this.vagas = vagas;
    }

    public double getPrecoInicial() {
        return precoInicial;
    }

    public void setPrecoInicial(double precoInicial) {
        this.precoInicial = precoInicial;
    }

    public double getPrecoFinal() {
        return precoFinal;
    }

    public void setPrecoFinal(double precoFinal) {
        this.precoFinal = precoFinal;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }
}
