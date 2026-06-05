package main;

import behavior.*;
import lib.Finch;
import robotAPI.FinchController;
import robotAPI.SensorManager;

import java.util.Scanner;

public class Main {
    public static void main() throws InterruptedException {
        Finch finch = new Finch();
        FinchController controller = new FinchController(finch);
        EmotionManager manager = new EmotionManager(controller);
        SensorManager sensmanger = new SensorManager(finch);
        EmotionEngine engine = new EmotionEngine(sensmanger, manager);
        Scanner scanner = new Scanner(System.in);

        new Thread(() -> {
            scanner.nextLine();
            controller.getLedController().changeColor("black");
            controller.getFaceController().off();
            System.exit(0);
        }).start();
        while (true) {
            System.out.printf(
                    "L=%d R=%d Dist=%.1f Sound=%d%n",
                    sensmanger.getLightL(),
                    sensmanger.getLightR(),
                    sensmanger.getDistance(),
                    sensmanger.getSound()
            );
            engine.updateMood();
            Thread.sleep(100);

        }

    }
}