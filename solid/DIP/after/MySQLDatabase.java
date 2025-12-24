package DIP.after;

public class MySQLDatabase implements IDatabase{
    @Override
    public void save(String data) {
        System.out.println("Saving to MySQL : " + data);
    }
}
