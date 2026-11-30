public class StudentDriver {
    public static void main(String[] args) {
        
        Student student1 = new Student("Mary Jones", 14, 46);
        Student student2 = new Student("John Stiner", 60, 173);
        Student student3 = new Student("Ari Samala", 31, 69);
        student3.addCourse(13, 52);

System.out.println("\nSetelah penambahan kredit:");
student3.displayStudent();
        student1.displayStudent();
        System.out.println();

        student2.displayStudent();
        System.out.println();

        student3.displayStudent();
    }
}