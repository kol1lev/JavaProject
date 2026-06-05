package behavior;

import robotAPI.*;

public class CalmMood implements Behavior {

    private FaceController faceController;
    private MovementController movementController;
    private LedController ledController;
    private SoundController soundController;

    public CalmMood(FinchController controller) {

        this.faceController = controller.getFaceController();
        this.movementController = controller.getMovementController();
        this.ledController = controller.getLedController();
        this.soundController = controller.getSoundController();
    }

    @Override
    public void perform() {

        ledController.fadeColor(
                0, 50, 100,
                0, 100, 100,
                120
        );



        ledController.fadeColor(
                0, 100, 100,
                100, 100, 100,
                120
        );


    }
}