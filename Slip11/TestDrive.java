package Slip11;

public class TestDrive {
    public static void main(String[] args) {
        // Original heart model
        HeartModel heartModel = new HeartModel();

        // Adapt it to BeatModelInterface
        BeatModelInterface adaptedHeart = new HeartAdapter(heartModel);

        adaptedHeart.initialize();

        for (int i = 0; i < 5; i++) {
            System.out.println("Heart BPM: " + adaptedHeart.getBPM());
            try {
                Thread.sleep(1000); // wait for 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        adaptedHeart.off();
    }
}
