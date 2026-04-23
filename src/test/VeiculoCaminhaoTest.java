package test;

import main.IVeiculo;
import main.VeiculoFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VeiculoCaminhaoTest {

    @Test
    void deveExecutarEntregaMaritima() {
        IVeiculo veiculo = VeiculoFactory.obterVeiculo("Caminhao");
        assertEquals("Pacote enviado por rota rodoviária", veiculo.entregar());
    }

    @Test
    void deveExecutarDevolucaoMaritima() {
        IVeiculo veiculo = VeiculoFactory.obterVeiculo("Caminhao");
        assertEquals("Pacote retornado por rota rodoviária", veiculo.devolucao());
    }
}
