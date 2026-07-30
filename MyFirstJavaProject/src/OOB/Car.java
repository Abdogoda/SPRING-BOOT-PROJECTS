package OOB;

public class Car {

    String model, color;
    static int noCars;

    Car(String model, String color){
        this.model = model;
        this.color = color;
        noCars++;
    }

    void drive(){
        System.out.println("You are driving the " + this.color + " " + this.model);
    }

    static void cars(){
        System.out.println("You have " + noCars + " cars.");
    }
}
