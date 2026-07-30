package OOB;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

//        Car Class
        Car car1 = new Car("Mustang", "Red");
        Car car2 = new Car("Corvette", "Blue");
        Car car3 = new Car("Charger", "Yellow");

        Car[] cars = {car1, car2, car3};
        for (Car car : cars) {
            String[] colors = {"Black", "White", "Green"};
            car.color = colors[random.nextInt(3)];

            car.drive();
        }
//        Access static ==> Attributes or methods belongs to the class not objects
        Car.cars();


//        ================================================================================
        System.out.println("*".repeat(40));
//        ================================================================================


//        Student Class
        User user1 = new User("Mia", "mia@gmail.com", "mia");
        Student student1 = new Student("Ali", "ali@gmail.com", "ali");
        Student student2 = new Student("Mo", "mo@gmail.com", "mo", 23, 3.56);

//        Use methods from the class
        student1.print(1);
        student2.print(); // Use the method in the parent class

//        Use methods from the parent class
        student1.login("ali@gmail.com", "ali");
        student2.login("mo@gmail.com", "wrong");

//        Use method overriding
        user1.whoAmI();
        student1.whoAmI();
        System.out.println(student1.toString());
    }
}
