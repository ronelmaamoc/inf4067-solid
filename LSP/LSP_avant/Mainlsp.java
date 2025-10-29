package inf4067.solid.LSP.LSP_avant;

public class Mainlsp {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();
        rectangle.setWidth(5);
        rectangle.setHeight(4); //Attend une aire de 20
        System.out.println("Rectangle area: " + rectangle.getArea());

        Rectangle square = new Square();
        square.setWidth(5);
        square.setHeight(4); // on attend une aire de 20 mais on aura 16
        System.out.println("Square area: " + square.getArea()); //resultat inattendu
    }

}
