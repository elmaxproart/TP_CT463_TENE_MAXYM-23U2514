package DIP.before;

public class OderProcessor {
    private MySQLDatabase database;
    public OderProcessor(){
        this.database=new MySQLDatabase();
    }
    public void processOder(String oder){
        database.save(oder);
    }
}