package robotAPI;

import lib.Finch;

public class MovementController {
    Finch finch;
    public MovementController (Finch finch){
        this.finch = finch;
    }

    public void turnLeft(){
        finch.setTurn("L", 90, 80);
    }

    public void turnRight(){
        finch.setTurn("R", 90, 80);
    }

    public void goForward(){
        finch.setMove("F", 15, 100);
    }

    public void goForward(int distance){
        finch.setMove("F", distance, 80);
    }

    public void goBackward(){
        finch.setMove("B", 10, 80);
    }

    public void goBackward(int distance, int speed){
        finch.setMove("B", distance, speed);
    }

    public void fastLeft(){
        finch.setTurn("L", 30, 100);
    }

    public void fastRight(){
        finch.setTurn("R", 30, 100);
    }

    public void slowLeft(){
        finch.setTurn("L", 30, 30);
    }

    public void slowRight(){
        finch.setTurn("R", 30, 30);
    }
}
