
import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ConversorTemperaturaTest {

    ConversorTemperatura conversor = new ConversorTemperatura();
    double precisao = 0.01;

    @Test
    public void testarCelsiusParaFahrenheit_CasoBordaCongelamento() {
        assertEquals(32.0, conversor.celsiusParaFahrenheit(0.0), precisao);
    }

    @Test
    public void testarCelsiusParaFahrenheit_CasoNormalEbulicao() {
        assertEquals(212.0, conversor.celsiusParaFahrenheit(100.0), precisao);
    }

    @Test
    public void testarCelsiusParaFahrenheit_CasoBordaIgualdade() {
        assertEquals(-40.0, conversor.celsiusParaFahrenheit(-40.0), precisao);
    }


    @Test
    public void testarFahrenheitParaCelsius_CasoBordaCongelamento() {
        assertEquals(0.0, conversor.fahrenheitParaCelsius(32.0), precisao);
    }

    @Test
    public void testarFahrenheitParaCelsius_CasoNormalEbulicao() {
        assertEquals(100.0, conversor.fahrenheitParaCelsius(212.0), precisao);
    }

    @Test
    public void testarFahrenheitParaCelsius_CasoBordaIgualdade() {
        assertEquals(-40.0, conversor.fahrenheitParaCelsius(-40.0), precisao);
    }
}