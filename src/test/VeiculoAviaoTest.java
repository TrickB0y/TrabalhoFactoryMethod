package test;

import main.IVeiculo;
import main.VeiculoFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VeiculoAviaoTest {

    @Test
    void deveExecutarEntregaAerea() {
        IVeiculo veiculo = VeiculoFactory.obterVeiculo("Aviao");
        assertEquals("Pacote enviado por rota aérea", veiculo.entregar());
    }

    @Test
    void deveExecutarDevolucaoAerea() {
        IVeiculo veiculo = VeiculoFactory.obterVeiculo("Aviao");
        assertEquals("Pacote retornado por rota aérea", veiculo.devolucao());
    }
}
