public class Student {
    private String name;
    private int age;
    private String major;

    private static int studentCount = 0;

    //Конструктор
    public Student(String name, int age, String major) {
        this.name = name;
        this.age = age;
        this.major = major;
        studentCount++;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getMajor() { return major; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setMajor(String major) { this.major = major; }

    public static int getStudentCount() {
        return studentCount;
    }
}