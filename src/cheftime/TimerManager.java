package cheftime;

import java.util.Scanner;

public class TimerManager {

    Dish dish;
    int remaining;
    TimerState state;

    public TimerManager(Dish dish) {
        this.dish = dish;
        this.remaining = dish.cookTimeSeconds;
        this.state = TimerState.STOPPED;

    }
    

    public void start(Scanner scanner) throws InterruptedException{

        String input;
        state = TimerState.RUNNING;

        System.out.println("Timer started for "+ dish.name + "!");

        while (remaining > 0 && state == TimerState.RUNNING) {
            int minutes = remaining / 60;
            int seconds = remaining % 60;
            System.out.print("\r" + minutes +  ":" + (seconds < 10 ? "0" + seconds : seconds) + " ");
            Thread.sleep(1000);
            remaining--;
        }

        if (state == TimerState.RUNNING) {
            System.out.println("\nTime's up! " + dish.name + "is ready!");
            state = TimerState.STOPPED;
        }

        return;
    }

    public void pause (Scanner scanner) throws InterruptedException {

        String input;
        state = TimerState.PAUSED;

        System.out.println("To add time: please type 'r' to restart");

        System.out.println("\nTimer paused! Press ENTER to resume, type 'r' to restart. ");

        input = scanner.nextLine().trim();

        if (input.equals("r")) {
            restart(scanner);
        } else {
            System.out.println("Resuming...");
            start(scanner);
        }

        return;

    }

    public void restart(Scanner scanner) throws InterruptedException{

        System.out.println("Restarting timer for  " + dish.name + "...");
        remaining = dish.cookTimeSeconds;
        state = TimerState.STOPPED;
        start(scanner);

        return;
    }
    
}