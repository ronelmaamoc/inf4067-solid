package inf4067.solid.ISP.ISP_avant;

public interface HumanWorker implements Worker {
    @Override
    public void work(){
        System.out.println("Human working");
    }

    @Override
    public void eat(){
        System.out.println("Human eating");
    }
}
