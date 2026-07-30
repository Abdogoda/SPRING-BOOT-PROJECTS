package OOB.ABSTRACT;

public class Triangle extends Shape implements Drawable{

    public double base, height;

    Triangle(double base, double height){
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Triangle...");
    }
}
