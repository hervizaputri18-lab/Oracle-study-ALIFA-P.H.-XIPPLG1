public class FishDriver {

    public static Fish nicestFish(Fish... fish) {
        Fish temp = fish[0];

        for (int i = 1; i < fish.length; i++) {
            if (fish[i].getFriendliness() > temp.getFriendliness()) {
                temp = fish[i];
            }
        }

        return temp;
    }

    public static void main(String[] args) {
        Fish fish1 = new Fish("AngelFish", 5);
        Fish fish2 = new Fish("Guppy", 3);

        System.out.println("Ikan 1: Amber");
        System.out.println("Jenis: " + fish1.typeOfFish);
        System.out.println("Keramahan: " + fish1.getFriendliness());

        System.out.println("\nIkan 2: James");
        System.out.println("Jenis: " + fish2.typeOfFish);
        System.out.println("Keramahan: " + fish2.getFriendliness());

        Fish nicest = nicestFish(fish1, fish2);

        System.out.println("\nIkan paling ramah: " + nicest.typeOfFish);
        System.out.println("Keramahan: " + nicest.getFriendliness());
    }
}