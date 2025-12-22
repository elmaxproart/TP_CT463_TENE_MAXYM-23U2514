package SRP.before;

public class Main {
    public static void main(String[] args) {
       Book book =new Book("Les principes SOLID","Etudiants de M1-GL","Revision des Principes SOLID");
       book.printToScreen();
       book.savetoDatabase();
       book.emprunter("Marcial");
    }
}