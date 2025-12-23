package ISP.before;

public class HumanWorker implements IWorker {
    @Override
    public void work() {
        System.out.println("Les humain travaillent");
    }

    @Override
    public void eat() {
        System.out.println("Les humain mangent");
    }
}
