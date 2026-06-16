public class Caminhao extends Veiculo {
    private int numeroDeEixos;

    public Caminhao(String placa, String modelo, double capacidadeCargaKg ,int numeroDeEixos){
        super(placa, modelo, capacidadeCargaKg);
        this.numeroDeEixos = numeroDeEixos;
    }

    public int getNumeroDeEixos() {
        return numeroDeEixos;
    }

    public void setNumeroDeEixos(int numeroDeEixos) {
        this.numeroDeEixos = numeroDeEixos;
    }

    @Override
    public double calcularCustoFrete(double distanciaKm) {
        return distanciaKm*4.5*numeroDeEixos;
    }
}
