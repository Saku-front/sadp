package Slip3AndSlip18;

import java.util.Observable;
import java.util.Observer;

public class CurrentConditionsDisplay implements Observer
{
	private float temperature;
    private float humidity;
    private float pressure;
    
    public CurrentConditionsDisplay(Observable observable) 
    {
        observable.addObserver(this); // register as observer
    }
    
    public void update(Observable obs, Object arg) {
        if (obs instanceof WeatherData) {
            WeatherData weatherData = (WeatherData) obs;
            this.temperature = weatherData.getTemperature();
            this.humidity = weatherData.getHumidity();
            this.pressure = weatherData.getPressure();
            display();
        }
    }
    
    public void display() {
        System.out.println("Current conditions: " + temperature + "°C and " + humidity + "% humidity "+ pressure + "% pressure.");
    }
}


