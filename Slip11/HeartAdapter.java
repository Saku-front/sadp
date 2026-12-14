package Slip11;

public class HeartAdapter implements BeatModelInterface {
    private HeartModel heartModel;

    public HeartAdapter(HeartModel heartModel) {
        this.heartModel = heartModel;
    }

    @Override
    public void initialize() {
        heartModel.start();
    }

    @Override
    public void on() {
        heartModel.start();
    }

    @Override
    public void off() {
        heartModel.stop();
    }

    @Override
    public int getBPM() {
        return heartModel.getHeartRate();
    }
}
