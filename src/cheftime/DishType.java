package cheftime;

public enum DishType {
    WHITE_RICE("White Rice", 18 * 60),
    BROWN_RICE("Brown Rice", 45 * 60),
    PASTA("Pasta", 10 * 60),
    EGG_NOODLES("Egg Noodles", 8 * 60),
    QUINOA("Quinoa", 15 * 60),
    SOFT_BOILED_EGG("Soft-Boiled Egg", 6 * 60),
    MEDIUM_BOILED_EGG("Medium-Boiled Egg", 8 * 60),
    HARD_BOILED_EGG("Hard-Boiled Egg", 12 * 60);

    String dishName;
    int cookTimeSeconds;

    private DishType(String dishName, int cookTimeSeconds) {
        this.dishName = dishName;
        this.cookTimeSeconds = cookTimeSeconds;
    }

}
