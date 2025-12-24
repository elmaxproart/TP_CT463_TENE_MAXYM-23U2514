package DIP.after;

public class OderProcessor {
    private IDatabase database;
    public OderProcessor(IDatabase database){
        this.database=database;
    }
    public void processOder(String oder){
        database.save(oder);
    }
}