public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Олена", 19, "Computer Science");
        Student s2 = new Student("Іван", 20, "Mathematics");
        Student s3 = new Student("Марія", 21, "Physics");

        System.out.println(s1.getName() + " (" + s1.getAge() + ") - " + s1.getMajor());
        System.out.println(s2.getName() + " (" + s2.getAge() + ") - " + s2.getMajor());
        System.out.println(s3.getName() + " (" + s3.getAge() + ") - " + s3.getMajor());

        System.out.println("Всього студентів створено: " + Student.getStudentCount());
    }
}