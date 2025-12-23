package ISP.before;

public class RobotWorker implements IWorker {

    @Override
    public void work() {
        System.out.println("Les Robots travaillent sans fatigue");
    }

    @Override
    public void eat() {
        System.out.println("L'on ne doit pas faire manger un robot");
        throw  new UnsupportedOperationException("Les Robots ne mangent pas");
    }
}
