public class CalculadoraIMC {

    public double calcular(double pesoEmKg, double alturaEmMetros) {
        if (alturaEmMetros <= 0) {

            return -1.0;
        }
        return pesoEmKg / (alturaEmMetros * alturaEmMetros);
    }

    public String classificar(double imc) {
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 24.9) {
            return "Normal";
        } else if (imc < 29.9) {
            return "Sobrepeso";
        } else {
            return "Obesidade";
        }
    }
}