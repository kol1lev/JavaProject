package behavior;

import robotAPI.*;

public class HappyMood implements Behavior {
    private FinchController controller;

    private FaceController faceController;
    private MovementController movementController;
    private LedController ledController;
    private SoundController soundController;
    public HappyMood(FinchController controller) {
        this.controller = controller;

        this.faceController = controller.getFaceController();
        this.movementController = controller.getMovementController();
        this.ledController = controller.getLedController();
        this.soundController = controller.getSoundController();
    }

    @Override
    public void perform(){

        faceController.happyFace(true);
        ledController.fadeColor(0, 100, 100, 0, 0, 100, 10);
        movementController.fastLeft();
        soundController.risingBeep();
        movementController.fastRight();
        faceController.happyFace(false);
        ledController.fadeColor(0, 0, 100, 100, 100, 100, 10);
        movementController.fastLeft();
        ledController.fadeColor(100, 100, 100, 0, 100, 100, 10);
        movementController.fastRight();
        soundController.risingBeep();
        ledController.fadeColor(0, 100, 100, 0, 0, 100, 10);
        movementController.fastLeft();
        movementController.fastRight();
        movementController.fastLeft();
        ledController.fadeColor(0, 0, 100, 100, 100, 100, 10);
        faceController.happyFace(true);
    }
}
