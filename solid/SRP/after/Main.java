package SRP.after;

public class Main {
    public static void main(String[] args) {
        BookSRP book = new BookSRP(
                "Le Petit Prince",
                "Antoine de Saint-Exupéry",
                "Ceci est le contenu du livre..."
        );

        BookPrinter printer = new BookPrinter();
        BookSaver saver = new BookSaver();
        BookBusinessLogic business = new BookBusinessLogic();

        System.out.println("=== Début du scénario SRP ===");
        printer.printToScreen(book);
        printer.printToHTML(book);

        saver.savetoFile(book);
        saver.savetoDatabase(book);

        business.emprunter(book, "Alice");
        business.autreService(book);
        System.out.println("=== Fin du scénario SRP ===");
    }
}
