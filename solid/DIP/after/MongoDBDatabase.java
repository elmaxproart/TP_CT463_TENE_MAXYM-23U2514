package DIP.after;

public class MongoDBDatabase implements IDatabase{
    @Override
    public void save(String data) {
        System.out.print("Saving to MongoDB:  "+ data);
    }
}
