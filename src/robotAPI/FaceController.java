package robotAPI;

import lib.Finch;

public class FaceController {
    private Finch finch;
    public FaceController(Finch finch){
        this.finch = finch;
    }

    public void happyFace(boolean type) {
        int[] faceMatrix1 = {
                0,1,0,1,0,
                0,1,0,1,0,
                0,1,0,1,0,
                1,0,0,0,1,
                0,1,1,1,0
        };
        int[] faceMatrix2 = {
                0,1,0,1,0,
                1,1,0,1,1,
                0,0,0,0,0,
                1,0,0,0,1,
                0,1,1,1,0
        };

        finch.setDisplay(type ? faceMatrix1 : faceMatrix2);
    }

    public void sadFace(boolean type) {
        int[] faceMatrix1 = {
                0,1,0,1,0,
                0,1,0,1,0,
                0,0,0,0,0,
                0,1,1,1,0,
                1,0,0,0,1
        };
        int[] faceMatrix2 = {
                0,1,0,1,0,
                0,1,0,1,0,
                0,1,0,1,0,
                0,0,0,0,0,
                0,0,0,0,0
        };

        finch.setDisplay(type ? faceMatrix1 : faceMatrix2);
    }

    public void angryFace(boolean type) {
        int[] faceMatrix1 = {
                1,0,0,0,1,
                0,1,0,1,0,
                0,0,0,0,0,
                0,1,1,1,0,
                1,0,0,0,1
        };
        int[] faceMatrix2 = {
                0,1,0,1,0,
                0,1,0,1,0,
                0,1,0,1,0,
                0,0,0,0,0,
                0,0,0,0,0
        };

        finch.setDisplay(type ? faceMatrix1 : faceMatrix2);
    }

    public void scaredFace(boolean type) {
        int[] faceMatrix1 = {
                0,1,0,1,0,
                0,0,0,0,0,
                0,1,1,1,0,
                1,0,0,0,1,
                0,1,1,1,0
        };
        int[] faceMatrix2 = {
                0,1,0,1,0,
                0,1,0,1,0,
                0,1,0,1,0,
                0,0,0,0,0,
                0,0,0,0,0
        };

        finch.setDisplay(type ? faceMatrix1 : faceMatrix2);
    }

    public void off() {
        int[] faceMatrix = {
                0,0,0,0,0,
                0,0,0,0,0,
                0,0,0,0,0,
                0,0,0,0,0,
                0,0,0,0,0
        };

        finch.setDisplay(faceMatrix);
    }
    private void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
