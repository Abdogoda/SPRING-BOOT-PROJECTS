package OOB.ABSTRACT;

public class Circle extends Shape implements Resizable{
    public double radius;
    public double factor;

    Circle(double radius){
        this.radius = radius;
        this.factor = 0;
    }

    @Override
    double area(){
        return this.factor != 0 ? Math.PI * radius * radius * factor : Math.PI * radius * radius;
    }

    @Override
    public void resize(double factor) {
        this.factor = factor;
        System.out.printf("Circle Resized by  %.1f%%\n", factor*100);
    }

    @Override
    public void resetSize() {
        this.factor = 0;
    }
}
