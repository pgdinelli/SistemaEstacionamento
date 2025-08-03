package entities;

public class Estacionamento {
    private double precoInicial;
    private double precoPorHora;
    private int horas;

    public Estacionamento() {
    }

    public Estacionamento(double precoInicial, double precoPorHora, int horas) {
        this.precoInicial = precoInicial;
        this.precoPorHora = precoPorHora;
        this.horas = horas;
    }


    /*public String getVagas() {
        return vagas;
    }

    public void setVagas(String vagas) {
        this.vagas = vagas;
    }
*/
    public double getPrecoInicial() {
        return precoInicial;
    }

    public void setPrecoInicial(double precoInicial) {
        this.precoInicial = precoInicial;
    }

    public double getprecoPorHora() {
        return precoPorHora;
    }

    public void setprecoPorHora(double precoPorHora) {
        this.precoPorHora = precoPorHora;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }
}
