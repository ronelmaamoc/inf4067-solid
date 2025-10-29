package inf4067.solid.DIP.DIP_apres;

public class Main {
    public static void main(String[] args) {
        Database database;

        MySQLDatabase database = new MySQLDatabase;
        OrderProcessor order = new OrderPrecessor(database);
        order.processOrder("Donnees a sauvegarder dans MySQL");

        MySQLDatabase database = new MongoDBDatabase;
        OrderProcessor order = new OrderPrecessor(database);
        order.processOrder("Donnees a sauvegarder dans MongoDB");
    }
}
