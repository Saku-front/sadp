package Slip6;

public class CommandPatternRemoteTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Receiver
        Light livingRoomLight = new Light();

        // Commands
        Command lightOn = new LightOnCommand(livingRoomLight);
        Command lightOff = new LightOffCommand(livingRoomLight);

        // Invoker
        RemoteControl remote = new RemoteControl();

        // Turn Light ON
        remote.setCommand(lightOn);
        remote.pressButton();

        // Turn Light OFF
        remote.setCommand(lightOff);
        remote.pressButton();
		
	}

}
