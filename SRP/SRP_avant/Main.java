
public class Main {
    public static void main(String[] args){
        Book book =  new Book("Les principe solid", "Etudiant de M1 GL", "Principe SOLID");
        book.printToScreen();
        book.saveToDataBase();
        book.emprunter("ronel");
    }

}
