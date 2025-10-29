package inf4067.solid.SRP.SRP_apres;

public class BookBusinnessLogic {
    public void emprunter(BookSRP book, String lecteur) {
        System.out.println(lecteur + " emprunte le livre : " + book.getTitle());
    }

    public void autresServices(BookSRP book) {
        // Autres services liés au livre
        System.out.println("Autre service métier du livre : " + book.getTitle());
    }
}
