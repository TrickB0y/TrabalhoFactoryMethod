package test;

import main.IVeiculo;
import main.VeiculoFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VeiculoFactoryTest {

    @Test
    void deveRetornarExcecaoParaVeiculoInexistente() {
        try {
            IVeiculo veiculo = VeiculoFactory.obterVeiculo("Bicicleta");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Veiculo inexistente", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaVeiculoInvalido() {
        try {
            IVeiculo veiculo = VeiculoFactory.obterVeiculo("Moto");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Veiculo inválido", e.getMessage());
        }
    }
}
