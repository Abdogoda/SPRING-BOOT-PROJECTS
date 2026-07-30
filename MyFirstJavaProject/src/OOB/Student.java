package OOB;

public class Student extends User {
    int age;
    double gpa;

    Student(String name, String email, String password){
        super(name, email, password);
        this.age = 0;
        this.gpa = 0;
    }

    Student(String name, String email, String password, int age, double gpa){
        super(name, email, password);
        this.age = age;
        this.gpa = gpa;
    }

    void print(int number){
        System.out.println("S" + number + ": " + this.name + " is " + this.age + " YO and have GPA of " + this.gpa);
    }

    @Override
    void whoAmI(){
        System.out.println("You are " + this.name + " and you are a student.");
    }
}
