package main;

public class VeiculoTrem implements IVeiculo {

    @Override
    public String entregar() {
        return "Pacote enviado por rota ferroviária";
    }

    @Override
    public String devolucao() {
        return "Pacote retornado por rota ferroviária";
    }
}
