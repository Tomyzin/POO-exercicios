public class ConversorTemperatura {

    // Função que converte Celsius para Fahrenheit
    public static double celsiusParaFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32;
    }

    public static void main(String[] args) {
        double temperaturaC = 25;
        double temperaturaF = celsiusParaFahrenheit(temperaturaC);
        System.out.println(temperaturaC + "°C equivalem a " + temperaturaF + "°F");
    }
}
