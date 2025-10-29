package inf4067.solid.DIP.DIP_apres;

public class MongoDBDatabase implements Database{
    @Override
    public void save(String data) {
        System.out.println("Saving data to MongoDB: " + data);
    }

}
