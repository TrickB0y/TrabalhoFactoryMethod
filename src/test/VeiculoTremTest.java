package test;

import main.IVeiculo;
import main.VeiculoFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VeiculoTremTest {

    @Test
    void deveExecutarEntregaFerroviaria() {
        IVeiculo veiculo = VeiculoFactory.obterVeiculo("Trem");
        assertEquals("Pacote enviado por rota ferroviária", veiculo.entregar());
    }

    @Test
    void deveExecutarDevolucaoFerroviaria() {
        IVeiculo veiculo = VeiculoFactory.obterVeiculo("Trem");
        assertEquals("Pacote retornado por rota ferroviária", veiculo.devolucao());
    }
}
