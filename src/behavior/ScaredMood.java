package behavior;

import robotAPI.*;

public class ScaredMood implements Behavior {

    private FaceController faceController;
    private MovementController movementController;
    private LedController ledController;
    private SoundController soundController;

    public ScaredMood(FinchController controller) {

        this.faceController = controller.getFaceController();
        this.movementController = controller.getMovementController();
        this.ledController = controller.getLedController();
        this.soundController = controller.getSoundController();
    }

    @Override
    public void perform() {

        // испуганное лицо
        faceController.scaredFace(true);

        // резкая вспышка
        ledController.changeColor("white");

        // испуганный звук
        soundController.scared();

        // резкое отступление
        movementController.goBackward(10, 100);

        // мигание
        ledController.changeColor("off");
        sleep(100);

        ledController.changeColor("white");
        sleep(100);

        ledController.changeColor("off");
        sleep(100);

        ledController.changeColor("cyan");

        // дрожание
        movementController.fastLeft();
        movementController.fastRight();
        movementController.fastLeft();

        // успокаивается
        ledController.fadeColor(
                0, 100, 100,
                0, 0, 40,
                80
        );


        faceController.scaredFace(false);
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