package robotAPI;

import lib.Finch;

public class SensorManager {

    private Finch finch;

    public SensorManager(Finch finch) {
        this.finch = finch;
    }

    public int getLightR() {
        return finch.getLight("R");
    }

    public int getLightL() {
        return finch.getLight("L");
    }

    public double getDistance() {
        return finch.getDistance();
    }

    private double[] getAcceleration() {
        return finch.getAcceleration();
    }

    public int getSound() {
        return finch.getSound();
    }

    public boolean isShake() {
        double[] coords1 = getAcceleration();
        sleep(10);
        double[] coords2 = getAcceleration();
        if (Math.abs(coords1[0] - coords2[0]) + Math.abs(coords1[1] - coords2[1]) + Math.abs(coords1[2] - coords2[2]) > 5){
            return true;
        }
        else return false;
    }

    public boolean isObstacleClose() {
        return getDistance() < 10;
    }

    public boolean isDark() {
        return getLightL() < 3 && getLightR() < 3;
    }

    public boolean isBright() {
        return getLightL() > 70 && getLightR() > 70;
    }

    public boolean isLoud() {
        return getSound() > 80;
    }

    private void sleep(int ms) {
        try {
            Thread.sleep(ms);
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    long lastCheck = System.currentTimeMillis();
    private void checkFar(){
        if (getDistance() > 50) {
            lastCheck = System.currentTimeMillis();
        }
    }
    private boolean isClose(){
        if (isObstacleClose()) {
            return true;
        }
        return false;
    }

    public boolean quickCloseUp(){
        checkFar();
        long now = System.currentTimeMillis();
        if (isClose() && now - lastCheck <= 3000){
            return true;
        }
        return false;
    }


    private long lastChangeTime = 0;
    private String lastSide = "";

    private int threshold = 13;

    public boolean isPetting() {

        int left = getLightL();
        int right = getLightR();

        long now = System.currentTimeMillis();

        boolean leftDark = left < threshold;
        boolean rightDark = right < threshold;

        // левый потемнел первым
        if (leftDark && !rightDark) {

            if (!lastSide.equals("L")) {
                lastSide = "L";
                lastChangeTime = now;
            }
        }

        // правый потемнел вторым
        if (rightDark && leftDark) {

            if (lastSide.equals("L")
                    && now - lastChangeTime < 800) {

                lastSide = "";
                return true;
            }
        }

        // обратная последовательность
        if (rightDark && !leftDark) {

            if (!lastSide.equals("R")) {
                lastSide = "R";
                lastChangeTime = now;
            }
        }

        if (leftDark && rightDark) {

            if (lastSide.equals("R")
                    && now - lastChangeTime < 800) {

                lastSide = "";
                return true;
            }
        }

        // сброс
        if (now - lastChangeTime > 1500) {
            lastSide = "";
        }

        return false;
    }
}