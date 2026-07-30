package OOB.ABSTRACT;

abstract public class Shape {
    abstract double area();

    void display(){
        System.out.println("I am a shape with area of " + area());
    }
}
