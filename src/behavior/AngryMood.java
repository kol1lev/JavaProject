package behavior;

import robotAPI.*;

public class AngryMood implements Behavior {

    private FaceController faceController;
    private MovementController movementController;
    private LedController ledController;
    private SoundController soundController;

    public AngryMood(FinchController controller) {

        this.faceController = controller.getFaceController();
        this.movementController = controller.getMovementController();
        this.ledController = controller.getLedController();
        this.soundController = controller.getSoundController();
    }

    @Override
    public void perform() {

        faceController.angryFace(true);

        ledController.changeColor("red");

        soundController.angry();

        movementController.goForward();

        movementController.fastLeft();
        movementController.fastRight();

        soundController.loseFallingBeep();

        ledController.fadeColor(
                100, 100, 0,
                100, 0, 0,
                200
        );

        faceController.angryFace(false);




    }
}