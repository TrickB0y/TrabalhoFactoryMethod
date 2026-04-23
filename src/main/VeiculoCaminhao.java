package main;

public class VeiculoCaminhao implements IVeiculo {

    @Override
    public String entregar() {
        return "Pacote enviado por rota rodoviária";
    }

    @Override
    public String devolucao() {
        return "Pacote retornado por rota rodoviária";
    }
}
