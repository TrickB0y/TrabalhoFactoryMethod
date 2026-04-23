package main;

public class VeiculoAviao implements IVeiculo{

    @Override
    public String entregar() {
        return "Pacote enviado por rota aérea";
    }

    @Override
    public String devolucao() {
        return "Pacote retornado por rota aérea";
    }
}
