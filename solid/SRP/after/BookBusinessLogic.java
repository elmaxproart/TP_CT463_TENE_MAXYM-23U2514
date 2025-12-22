package SRP.after;

public class BookBusinessLogic {
    public void emprunter(BookSRP book ,String lecteur){
        System.out.println("\nEmprunte du livre "+book.getTitle()+" par"+ lecteur);
    }
    public void autreService(BookSRP book){
        System.out.println("\nAutre logique metier sur le livre "+book.getTitle());
    }
}
