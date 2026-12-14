package Slip11;

import java.util.*;

public class HeartModel {
    private int heartRate = 70;
    private Random rand = new Random();

    public int getHeartRate() {
        // Simulate real-time fluctuation
        heartRate += rand.nextInt(5) - 2; // fluctuates ±2 bpm
        return heartRate;
    }

    public void start() {
        System.out.println("HeartModel started.");
    }

    public void stop() {
        System.out.println("HeartModel stopped.");
    }
}
