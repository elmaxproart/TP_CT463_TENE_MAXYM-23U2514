package ISP.after;

public class HumanWorker implements IEatable{
    @Override
    public void eat() {
        System.out.println("Les humains travaillent");
    }

    @Override
    public void work() {
        System.out.println("Les humains mangent");
    }
}
