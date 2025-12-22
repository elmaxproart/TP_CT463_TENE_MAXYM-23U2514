package OCP.after;

public class Rectangle extends Shape {
    private double width;
    private double height;
    public Rectangle(double width,double height){
        super();
        this.height=height;
        this.width=width;
    }
    public double getHeight() {return height;}

    public double getWidth() {return width;}

    @Override
    public double calculateArea() {
        return super.area =width*height;
    }
}
