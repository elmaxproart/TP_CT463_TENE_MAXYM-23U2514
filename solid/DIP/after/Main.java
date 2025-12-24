package DIP.after;


public class Main {
    public static void main(String[] args) {
        IDatabase database;

        database= new MySQLDatabase();
        OderProcessor order = new OderProcessor(database);
        order.processOder("'Donnees a sauvegarder\n'");

        database= new MongoDBDatabase();
        OderProcessor order1 = new OderProcessor(database);
        order1.processOder("'Donnees a sauvegarder\n'");
    }
}