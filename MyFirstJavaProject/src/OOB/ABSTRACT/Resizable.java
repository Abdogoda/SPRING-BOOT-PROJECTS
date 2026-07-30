package OOB.ABSTRACT;

public interface Resizable {
    void resize(double factor);
    void resetSize();

    default void doubleSize() {
        resize(2.0);
    }
}
