public class Student {
    private String name;
    private int credit;
    private double gpa;
    private int qualityPoints;

    // Constructor
    public Student(String name, int credit, int qualityPoints) {
        this.name = name;
        this.credit = credit;
        this.qualityPoints = qualityPoints;
        this.gpa = calculateGPA();
    }

    // Menghitung GPA
    public double calculateGPA() {
        if (credit == 0) {
            return 0;
        }

        return (double) qualityPoints / credit;
    }

    // Menambahkan kredit dan poin mutu
    public void addCourse(int credit, int qualityPoints) {
        this.credit += credit;
        this.qualityPoints += qualityPoints;
        this.gpa = calculateGPA();
    }

    public String getName() {
        return name;
    }

    public int getCredit() {
        return credit;
    }

    public int getQualityPoints() {
        return qualityPoints;
    }

    public double getGPA() {
        return gpa;
    }

    public void displayStudent() {
        System.out.println("Nama: " + name);
        System.out.println("Kredit: " + credit);
        System.out.println("Poin Mutu: " + qualityPoints);
        System.out.println("GPA: " + gpa);
    }
}
