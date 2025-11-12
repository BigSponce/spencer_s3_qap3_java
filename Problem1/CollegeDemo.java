package Problem1;

public class CollegeDemo {
    public static void main(String[] args) {
        Person bob = new Person ("Coach Bob", 27, "M");
        Student lynn = new Student ("Lynn Brooke", 16, "F", "HS54382", 3.5);
        Teacher mrJava = new Teacher ("Duke Java", 34, "M", "Computer Science", 50000);
        CollegeStudent ima = new CollegeStudent("Ima Frosh", 18, "F", "UC4432", 4.0, "English", 1);

        System.out.println(bob);
        System.out.println(lynn);
        System.out.println(mrJava);
        System.out.println(ima);
    }
}
