package test;

import main.IVeiculo;
import main.VeiculoFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VeiculoNavioTest {

    @Test
    void deveExecutarEntregaMaritima() {
        IVeiculo veiculo = VeiculoFactory.obterVeiculo("Navio");
        assertEquals("Pacote enviado por rota marítima", veiculo.entregar());
    }

    @Test
    void deveExecutarDevolucaoMaritima() {
        IVeiculo veiculo = VeiculoFactory.obterVeiculo("Navio");
        assertEquals("Pacote retornado por rota marítima", veiculo.devolucao());
    }
}
