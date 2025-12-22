package SRP.after;

public class BookSaver {
    public  void savetoDatabase(BookSRP book){
        System.out.println("Sauvrgarde du livre [ "+ book.getTitle() +" ]en base de donnee...");
    }
    public  void savetoFile(BookSRP book){
        System.out.println("Sauvrgarde du livre [ "+ book.getTitle() +" ]dans un ficher...");
    }

}
