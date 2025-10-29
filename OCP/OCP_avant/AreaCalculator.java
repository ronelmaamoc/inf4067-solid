
public class AreaCalculator {
    public double caculateArea(Object shape){
        if (shape instanceof Rectangle){
            Rectangle rectangle = (Rectangle) shape;
            return rectangle.getLength() * rectangle.getWidth();
        } else if (shape instanceof Circle){
            Circle circle = (Circle) shape;
            return Math.PI * Math.pow(circle.getRadius(), 2);
        
        }
        throw new IllegalArgumentException("Unknown shape");
    }

}
