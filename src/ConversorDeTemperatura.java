import java.util.Scanner;

public class ConversorDeTemperatura {
    double temperaturaCelsius; //atributos da classe
    double temperatuFahrenheit;
    double temperaturaKelvin;

    public void solicitarTemperaturaEmCelsius(){
        Scanner leitorString = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        temperaturaCelsius = leitorString.nextDouble();

        calcularConversaoParaFahrenheit();
    }

    public void calcularConversaoParaFahrenheit(){
       // Scanner leitorDouble = new Scanner(System.in);
        temperatuFahrenheit = (temperaturaCelsius * 1.8) + 32;

        calcularConversaoParaKevin();
    }

    public void calcularConversaoParaKevin(){
        temperaturaKelvin = temperaturaCelsius + 273.15;

        System.out.println(temperaturaCelsius + "°C" + " equivalem a: " );
        System.out.println( temperatuFahrenheit +"°F" + " (Fahrenheit) ");
        System.out.println(temperaturaKelvin + "°K" + " (Kevin) " );
    }

}
