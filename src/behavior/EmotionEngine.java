package behavior;

import robotAPI.SensorManager;

public class EmotionEngine {

    private SensorManager sensors;
    private EmotionManager emotions;

    private long lastMoodChange = 0;

    public EmotionEngine(
            SensorManager sensors,
            EmotionManager emotions
    ) {
        this.sensors = sensors;
        this.emotions = emotions;
    }

    public void updateMood() {

        long now = System.currentTimeMillis();

        if (sensors.isLoud() || sensors.isShake()) {
            emotions.setMood(MoodType.ANGRY);
            lastMoodChange = now;
            return;
        }

        if (sensors.quickCloseUp()) {
            emotions.setMood(MoodType.SCARED);
            lastMoodChange = now;
            return;
        }

        if (sensors.isDark()) {
            emotions.setMood(MoodType.SAD);
            lastMoodChange = now;
            return;
        }

        if (sensors.isPetting()) {
                emotions.setMood(MoodType.HAPPY);
                lastMoodChange = now;
                return;

        }
        if (now - lastMoodChange > 5000) {
            emotions.setMood(MoodType.CALM);
            lastMoodChange = now;
        }
    }

    private void sleep(int ms) {
        try {
            Thread.sleep(ms);
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}