package behavior;

import robotAPI.FinchController;

public class EmotionManager {

    private FinchController controller;

    public EmotionManager(FinchController controller) {
        this.controller = controller;
    }

    public void setMood(MoodType moodType) {

        Behavior mood = switch (moodType) {

            case HAPPY -> new HappyMood(controller);

            case SAD -> new SadMood(controller);

            case ANGRY -> new AngryMood(controller);

            case CALM -> new CalmMood(controller);

            case SCARED -> new ScaredMood(controller);
        };

        mood.perform();
    }
}