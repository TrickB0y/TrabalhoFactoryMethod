package main;

public class VeiculoNavio implements IVeiculo {

    @Override
    public String entregar() {
        return "Pacote enviado por rota marítima";
    }

    @Override
    public String devolucao() {
        return "Pacote retornado por rota marítima";
    }
}
