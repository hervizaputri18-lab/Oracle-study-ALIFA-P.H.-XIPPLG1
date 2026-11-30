public class Fish {
    String typeOfFish;
    int friendliness;
    public int getFriendliness() {
    return friendliness;
}
    // Constructor tanpa parameter
    public Fish() {
        typeOfFish = "Unknown";
        friendliness = 3;
    }

    // Constructor dengan parameter
    public Fish(String t, int f) {
        typeOfFish = t;
        friendliness = f;
    }
}