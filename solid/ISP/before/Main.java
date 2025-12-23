package ISP.before;

public class Main {
    public static void main(String[] args) {
        System.out.println("===test avec 4 objects===\n\n");
        new HumanWorker().eat();
        new HumanWorker().work();
       
        new RobotWorker().work();
        new RobotWorker().eat();
    }
}