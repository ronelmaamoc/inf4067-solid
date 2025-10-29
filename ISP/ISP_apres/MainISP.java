package inf4067.solid.ISP.ISP_apres;

public class MainISP {
    public static void main(String[] args) {
        Eatable human = new HumainWorker();
        human.work();
        human.eat();

        Workable robot = new RobotWorker();
        robot.work();
    }

}
