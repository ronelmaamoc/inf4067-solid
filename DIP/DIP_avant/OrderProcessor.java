package inf4067.solid.DIP.DIP_avant;

public class OrderProcessor {
    private MySQLDatabase database;

    public OrderProcessor() {
        this.database = new MySQLDatabase();
    }

    public void processOrder(String orderData) {

        database.save(orderData);
    }

}
