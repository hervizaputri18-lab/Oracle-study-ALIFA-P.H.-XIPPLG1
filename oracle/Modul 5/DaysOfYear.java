public class DaysOfYear {
    public static void main(String[] args) {

        String[] days = {
            "Minggu", "Senin", "Selasa", "Rabu",
            "Kamis", "Jumat", "Sabtu"
        };

        for (int day = 1; day <= 365; day++) {
            System.out.println("Hari ke-" + day + ": " + days[(day - 1) % 7]);
        }
    }
}