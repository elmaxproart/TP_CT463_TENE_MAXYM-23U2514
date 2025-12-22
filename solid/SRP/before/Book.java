package SRP.before;

public class Book {
    private String title;
    private String author;
    private String content;

    public Book(String title,String author ,String content){
        this.title=title;
        this.author=author;
        this.content=content;
    }
    //Reponsabilite 1 : Gerer les donnees du livre
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getContent() {
        return content;
    }
    //Reponsabilite 2: afficher le livre
    public void printToScreen(){
        System.out.println("Titre:" + title);
        System.out.println("Auteur:" + author);
        System.out.println("Contenu:" + content);
    }
    //Reponsabilite 3 : sauvegarder les livre (persistance)
    public  void savetoDatabase(){
        System.out.println("Sauvrgarde du livre [ "+title+" ]en base de donnee...");
    }
    //Reponsabilite 4: logique metier
    public  void emprunter(String lecteur){
        System.out.println("emprunt du livre[ "+title+" ] par [ " +lecteur+" ]");
    }

}
