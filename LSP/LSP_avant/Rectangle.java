package inf4067.solid.LSP.LSP_avant;

public class Rectangle {
    protected double height;
    protected double width;

    public void  setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public int getArea() {
        return (int) (width * height);
    }
}
