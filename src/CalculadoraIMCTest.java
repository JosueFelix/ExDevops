
import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculadoraIMCTest {

    CalculadoraIMC calcIMC = new CalculadoraIMC();

    @Test
    public void testarClassificacaoAbaixoDoPeso() {
        assertEquals("Abaixo do peso", calcIMC.classificar(17.5));
        assertEquals("Abaixo do peso", calcIMC.classificar(18.49));
    }

    @Test
    public void testarClassificacaoNormal() {
        assertEquals("Normal", calcIMC.classificar(18.5));
        assertEquals("Normal", calcIMC.classificar(22.0));
        assertEquals("Normal", calcIMC.classificar(24.89));
    }

    @Test
    public void testarClassificacaoSobrepeso() {
        assertEquals("Sobrepeso", calcIMC.classificar(24.9));
        assertEquals("Sobrepeso", calcIMC.classificar(27.0));
        assertEquals("Sobrepeso", calcIMC.classificar(29.89));
    }

    @Test
    public void testarClassificacaoObesidade() {
        assertEquals("Obesidade", calcIMC.classificar(29.9));
        assertEquals("Obesidade", calcIMC.classificar(35.0));
    }

    @Test
    public void testarCalculoExatoIMC() {
        double imc = calcIMC.calcular(80, 1.80);
        assertEquals(24.69, imc, 0.01);
        assertEquals("Normal", calcIMC.classificar(imc));
    }
}