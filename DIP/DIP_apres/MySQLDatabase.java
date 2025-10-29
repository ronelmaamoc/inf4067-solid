package inf4067.solid.DIP.DIP_apres;

public class MySQLDatabase implements Database {
    @Override
    public void save(String data) {
        System.out.println("Saving data to MySQL Database: " + data);
    }

}
