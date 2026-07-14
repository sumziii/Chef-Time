package cheftime;

import java.util.Scanner;

public class Main {
    public static void main (String[] args) throws InterruptedException{

        Scanner scanner = new Scanner(System.in);
        String choiceText;
        int choice;
    
        System.out.println("Meet Chef Time!");
        System.out.println("1. Choose a dish");
        System.out.println("2. Enter a custom dish");
        System.out.println("Pick an option: ");

        choiceText = scanner.nextLine();
        choice = Integer.parseInt(choiceText);

        if (choice == 1) {
            presentDishMenu(scanner);
        } else if (choice ==2) {
            customDishMenu(scanner);
        } else {
            System.out.println("Invalid choice. Please restart and choose either 1 or 2.");
        }
        return;
    }

    public static void presentDishMenu(Scanner scanner) throws InterruptedException {
        String choiceText;
        int choice;
        DishType selectedType;
        
        System.out.println("Choose a dish!");
        System.out.println("1. White Rice");
        System.out.println("2. Brown Rice");
        System.out.println("3. Pasta");
        System.out.println("4. Egg Noodles");
        System.out.println("5. Soft-Boiled Egg");
        System.out.println("6. Medium-Boiled Egg");
        System.out.println("7. Hard-Boiled Egg");
        System.out.println("8. Quinoa");

        choiceText = scanner.nextLine();
        choice = Integer.parseInt(choiceText);

        if(choice==1){
            selectedType = DishType.WHITE_RICE;
        } else if (choice == 2) {
            selectedType = DishType.BROWN_RICE;
        } else if (choice == 3) {
            selectedType = DishType.PASTA;
        } else if (choice == 4) {
            selectedType = DishType.EGG_NOODLES;
        } else if (choice == 5) {
            selectedType = DishType.SOFT_BOILED_EGG;
        } else if (choice == 6) {
            selectedType = DishType.MEDIUM_BOILED_EGG;
        } else if (choice == 7) {
            selectedType = DishType.HARD_BOILED_EGG;
        } else if (choice == 8) {
            selectedType = DishType.QUINOA;
        } else {
            System.out.println("Invalid choice. Please restart and choose a number between 1 and 8.");
            return;
        }

        Dish myDish = new Dish(selectedType);
        myDish.describe();
        TimerManager timer = new TimerManager(myDish);
        timer.start(scanner);
    }

    public static void customDishMenu(Scanner scanner) throws InterruptedException {
        String customName;
        String minutesText;
        int minutes;

        System.out.println("Enter the name of your dish: ");
        customName = scanner.nextLine();

        System.out.println("Enter the cook time in minutes: ");
        minutesText = scanner.nextLine();
        minutes = Integer.parseInt(minutesText);

        Dish customDish = new Dish(customName, minutes * 60);
        customDish.describe();
        TimerManager timer = new TimerManager(customDish);
        timer.start(scanner);

        return;
    }
    
}