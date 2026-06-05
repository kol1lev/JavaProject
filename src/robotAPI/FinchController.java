package robotAPI;
import lib.Finch;

public class FinchController {
    private Finch finch;
    private MovementController movementController;
    private LedController ledController;
    private SoundController soundController;
    private FaceController faceController;
    public FinchController (Finch finch) {
        this.finch = finch;
        this.movementController = new MovementController(finch);
        this.ledController = new LedController(finch);
        this.soundController = new SoundController(finch);
        this.faceController = new FaceController(finch);
    }

    public void demonstrate(){
        soundController.sadDeep();
    }

    public LedController getLedController() {
        return ledController;
    }

    public MovementController getMovementController() {
        return movementController;
    }

    public SoundController getSoundController() {
        return soundController;
    }

    public FaceController getFaceController() {
        return faceController;
    }
}
