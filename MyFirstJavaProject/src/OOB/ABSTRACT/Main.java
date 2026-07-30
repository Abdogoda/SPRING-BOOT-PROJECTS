package OOB.ABSTRACT;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        //    Shape shape = new Shape(); // Cannot Be initiate because it's an abstract class

        Circle circle = new Circle(10);
        Triangle triangle = new Triangle(41, 10);

        circle.display();
        circle.resize(0.2);
        circle.display();

        triangle.display(); // method from abstract class
        triangle.draw(); // method form Drawable interface
        triangle.printDescription(); // public method from interface

//      Runtime Polymorphism
        Scanner scanner = new Scanner(System.in);

        Shape shape;

        System.out.print("Would like to display a circle or triangle? (1 = circle, 2 = triangle): ");
        int choice = scanner.nextInt();

        if(choice == 1){
            System.out.print("Enter the radius of the circle: ");
            double radius = scanner.nextDouble();

            shape = new Circle(radius);
            shape.display();
        } else if (choice == 2) {
            System.out.print("Enter the base of the triangle: ");
            double base = scanner.nextDouble();

            System.out.print("Enter the height of the triangle: ");
            double height = scanner.nextDouble();

            shape = new Triangle(base, height);
            shape.display();
        }
    }
}


