package behavior;

import robotAPI.*;

public class SadMood implements Behavior {

    private FaceController faceController;
    private MovementController movementController;
    private LedController ledController;
    private SoundController soundController;

    public SadMood(FinchController controller) {

        this.faceController = controller.getFaceController();
        this.movementController = controller.getMovementController();
        this.ledController = controller.getLedController();
        this.soundController = controller.getSoundController();
    }

    @Override
    public void perform() {

        faceController.sadFace(true);

        ledController.fadeColor(
                100, 0, 0,
                0, 0, 100,
                80
        );

        movementController.slowRight();

        movementController.goBackward(6, 20);

        soundController.sad();

        movementController.slowLeft();

        ledController.fadeColor(
                100, 0, 100,
                0, 0, 100,
                100
        );

        soundController.sadFallingBeep();

        faceController.sadFace(false);
    }
}