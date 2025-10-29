package inf4067.solid.SRP.SRP_apres;

public class BookSaver {

    public void saveToDatabase(BookSRP book) {
        System.out.println("Sauvegarde de '" + book.getTitle() + "' en base de données.");
    }

    public void saveToFile(BookSRP book, String fileName) {
        System.out.println("Sauvegarde de '" + book.getTitle() + "' dans le fichier " + fileName);
    }
}
