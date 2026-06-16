public class Van extends Veiculo{

    public Van(String placa, String modelo, double capacidadeCargaKg){
        super(placa, modelo, capacidadeCargaKg);
    }

    @Override
    public double calcularCustoFrete(double distanciaKm) {
        return capacidadeCargaKg <= 1000 ? distanciaKm*2.5 : (distanciaKm*2.5)+30;
    }
}
