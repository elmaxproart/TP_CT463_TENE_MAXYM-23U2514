package OCP.after;

public class Circle extends Shape {
    private double raduis;
    public Circle(double raduis){
        super();
        this.raduis=raduis;
    }

    public double getRaduis() {
        return raduis;
    }

    @Override
    public double calculateArea() {

        return super.area=Math.PI*raduis*raduis;
    }
}
