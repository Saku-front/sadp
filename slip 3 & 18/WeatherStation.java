package Slip3AndSlip18;

public class WeatherStation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WeatherData wd = new WeatherData();
		
		CurrentConditionsDisplay ccd = new CurrentConditionsDisplay(wd);
		
		wd.setMesurements(30.2f, 65.5f, 1013.1f);
		wd.setMesurements(32.0f, 70.0f, 1012.5f);
		wd.setMesurements(28.9f, 60.2f, 1011.0f);

	}

}
