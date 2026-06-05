package robotAPI;

import lib.Finch;

public class LedController {

    private Finch finch;

    public LedController(Finch finch) {
        this.finch = finch;
    }

    private void setColorAll(int r, int g, int b) {
        finch.setBeak(r, g, b);
        finch.setTail("all", r, g, b);
    }

    public void changeColor(String color) {
        color = color.toLowerCase();

        switch (color) {

            case "red":
                setColorAll(100, 0, 0);
                break;

            case "green":
                setColorAll(0, 100, 0);
                break;

            case "blue":
                setColorAll(0, 0, 100);
                break;

            case "yellow":
                setColorAll(100, 100, 0);
                break;

            case "orange":
                setColorAll(100, 50, 0);
                break;

            case "purple":
                setColorAll(50, 0, 50);
                break;

            case "pink":
                setColorAll(100, 40, 70);
                break;

            case "cyan":
                setColorAll(0, 100, 100);
                break;

            case "white":
                setColorAll(100, 100, 100);
                break;

            case "gray":
                setColorAll(50, 50, 50);
                break;

            case "black":
            case "off":
                setColorAll(0, 0, 0);
                break;

            case "lime":
                setColorAll(50, 100, 0);
                break;

            case "magenta":
                setColorAll(100, 0, 100);
                break;

            case "brown":
                setColorAll(60, 30, 10);
                break;

            case "sky":
            case "skyblue":
                setColorAll(50, 80, 100);
                break;

            default:
                setColorAll(100, 100, 100);
                break;
        }
    }

    public void happyColor() {
        long endTime = System.currentTimeMillis() + 5000;

        while (System.currentTimeMillis() < endTime) {

            fadeColor(0, 100, 100, 0, 0, 100, 50);       // cyan -> blue
            fadeColor(0, 0, 100, 100, 100, 100, 50);     // blue -> white
            fadeColor(100, 100, 100, 0, 100, 100, 50);   // white -> cyan
        }

        setColorAll(0, 0,0 );
    }

    public void fadeColor(int r1, int g1, int b1,
                           int r2, int g2, int b2,
                           int time) {

        int steps = 20;
        int delay = time / steps;

        for (int i = 0; i <= steps; i++) {

            float t = (float) i / steps;

            int r = (int) (r1 + t * (r2 - r1));
            int g = (int) (g1 + t * (g2 - g1));
            int b = (int) (b1 + t * (b2 - b1));

            setColorAll(r, g, b);
            sleep(delay);
        }
    }

    private void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}