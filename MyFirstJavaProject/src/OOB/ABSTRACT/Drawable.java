package OOB.ABSTRACT;

public interface Drawable {

    void draw();

//    Default method - provides common implementation
    default void printDescription(){
        System.out.println("This is a drawable shape");
    }
}
