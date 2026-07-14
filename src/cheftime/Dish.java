package cheftime;

public class Dish {
    String name;
    int cookTimeSeconds;

    public Dish(String name, int cookTimeSeconds) {
        this.name = name;
        this.cookTimeSeconds = cookTimeSeconds;
    }

    public Dish (DishType type) {
        this.name = type.dishName;
        this.cookTimeSeconds = type.cookTimeSeconds;
    } 

    public String getFormattedTime() {
        int minutes = cookTimeSeconds / 60;
        int seconds = cookTimeSeconds % 60;
        return minutes + ":" + (seconds < 10 ? "0" + seconds : seconds);
    }

    public void describe() {
        System.out.println("Dish Name: " + name);
        System.out.println("Time: " + getFormattedTime());
    }

}
