package inf4067.solid.ISP.ISP_avant;

public class RobotWorker implements Worker {

    @Override
    public void work(){
        System.out.println("les robots travaillent sans fatigue");
    }

    @Override
    public void eat(){
        // Les robots ne mangent pas
        System.out.println("on ne doit pas faire manger un robot");
        throw new UnsupportedOperationException("Les robots ne mangent pas");
    }
}
