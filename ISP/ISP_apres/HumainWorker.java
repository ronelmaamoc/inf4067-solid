package inf4067.solid.ISP.ISP_apres;

public class HumainWorker implements Eatable {
    @Override
    public void work() {
        System.out.println("les humains travaillent");
    }

    @Override
    public void eat() {
        System.out.println("les humains mangent");
    }

}
