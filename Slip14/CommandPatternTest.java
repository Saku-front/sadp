package Slip14;

public class CommandPatternTest {
    public static void main(String[] args) {
    	
        RemoteControl remote = new RemoteControl();

        // Light commands
        Light livingRoomLight = new Light();
        Command lightOn = new LightOnCommand(livingRoomLight);
        Command lightOff = new LightOffCommand(livingRoomLight);

        // Garage door command
        GarageDoor garageDoor = new GarageDoor();
        Command garageUp = new GarageDoorUpCommand(garageDoor);

        // Stereo command
        Stereo stereo = new Stereo();
        Command stereoCD = new StereoOnWithCDCommand(stereo);

        // Test Light ON
        remote.setCommand(lightOn);
        remote.pressButton();

        // Test Light OFF
        remote.setCommand(lightOff);
        remote.pressButton();

        // Test Garage Door
        remote.setCommand(garageUp);
        remote.pressButton();

        // Test Stereo
        remote.setCommand(stereoCD);
        remote.pressButton();
        
    }
}
