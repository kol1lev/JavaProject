package robotAPI;

import lib.Finch;

public class SoundController {

    private Finch finch;

    public SoundController(Finch finch) {
        this.finch = finch;
    }

    // =========================
    // BASIC
    // =========================

    public void beep() {
        finch.playNote(60, 0.2);
    }

    public void doubleBeep() {
        beep();
        sleep(200);
        beep();
    }

    public void longBeep() {
        finch.playNote(55, 1.0);
    }

    public void randomBeep() {
        int note = 40 + (int)(Math.random() * 80);
        double beats = 0.1 + Math.random() * 0.5;

        finch.playNote(note, beats);
    }

    // =========================
    // HAPPY
    // =========================

    public void happy() {
        risingBeep();

        finch.playNote(85, 0.2);
        sleep(100);

        finch.playNote(90, 0.3);
    }

    public void risingBeep() {
        for (int note = 50; note <= 90; note += 5) {
            finch.playNote(note, 0.15);
            sleep(80);
        }
    }

    // =========================
    // SAD
    // =========================

    public void sad() {

        finch.playNote(60, 0.3);
        sleep(200);

        finch.playNote(58, 0.4);
        sleep(200);

        finch.playNote(55, 0.5);
        sleep(250);

        finch.playNote(50, 1.0);
    }

    public void sadDeep() {

        finch.playNote(60, 0.3);
        sleep(200);

        finch.playNote(62, 0.2);
        sleep(150);

        sleep(300);

        finch.playNote(58, 0.4);
        sleep(200);

        finch.playNote(55, 0.5);
        sleep(250);

        finch.playNote(52, 0.7);
        sleep(300);

        finch.playNote(48, 1.2);
    }

    public void sadFallingBeep() {
        for (int note = 80; note >= 40; note -= 2) {
            finch.playNote(note, 0.2);
            sleep(80);
        }
    }

    // =========================
    // ANGRY
    // =========================

    public void angry() {
        // Эффект резкого рычания/вибрации
        for (int i = 0; i < 6; i++) {
            // Быстрое переключение между очень высокой и низкой нотой
            // создает эффект агрессивного скрежета
            finch.playNote(95, 0.05);
            finch.playNote(40, 0.05);
        }

        sleep(100);

        // Финальный резкий "крик" на диссонирующих нотах
        for (int i = 0; i < 3; i++) {
            finch.playNote(100, 0.1);
            finch.playNote(101, 0.1); // Малая секунда - очень резкий диссонанс
        }

        // Длинная, неприятная высокая нота в конце
        finch.playNote(110, 0.5);
    }


    public void spam() {
        for (int i = 0; i < 10; i++) {
            finch.playNote(80, 0.1);
            sleep(200);
        }
    }

    // =========================
    // CALM
    // =========================

    public void calm() {

        finch.playNote(55, 0.5);
        sleep(300);

        finch.playNote(60, 0.5);
        sleep(300);

        finch.playNote(64, 0.8);
    }

    // =========================
    // SCARED
    // =========================

    public void scared() {

        for (int i = 0; i < 3; i++) {

            finch.playNote(100, 0.1);
            sleep(80);

            finch.playNote(110, 0.1);
            sleep(80);
        }
    }

    // =========================
    // CONFUSED
    // =========================

    public void confused() {

        finch.playNote(60, 0.2);
        sleep(150);

        finch.playNote(67, 0.2);
        sleep(150);

        finch.playNote(63, 0.3);
    }

    // =========================
    // LOSE / GAME OVER
    // =========================

    public void lose() {
        loseFallingBeep();

        finch.playNote(35, 1.5);
    }

    public void loseFallingBeep() {
        for (int note = 50; note >= 32; note -= 1) {
            finch.playNote(note, 0.2);
            sleep(80);
        }
    }

    // =========================
    // WIN
    // =========================

    public void win() {

        finch.playNote(70, 0.2);
        sleep(100);

        finch.playNote(75, 0.2);
        sleep(100);

        finch.playNote(82, 0.4);
    }

    // =========================

    private void sleep(int ms) {
        try {
            Thread.sleep(ms);
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}