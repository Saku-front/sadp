package Slip15;

public class Amplifier {
    public void on() {
        System.out.println("Amplifier ON");
    }

    public void setDVD(DVDPlayer dvd) {
        System.out.println("Amplifier set to DVD input");
    }

    public void setSurroundSound() {
        System.out.println("Surround sound enabled");
    }

    public void setVolume(int level) {
        System.out.println("Volume set to " + level);
    }

    public void off() {
        System.out.println("Amplifier OFF");
    }
}