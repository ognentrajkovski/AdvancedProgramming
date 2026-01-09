package aud5.Box;

public class Circle implements Drawable<Circle>{

    private int radius;
    @Override
    public Circle draw() {
        return this;
    }
}
