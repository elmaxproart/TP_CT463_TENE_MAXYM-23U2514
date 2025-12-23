package LSP.after;

public class Rectangle implements IShape {
    private int width;
    private int height;
    public Rectangle(int w,int h){
        this.width=w;
        this.height=h;
    }
    @Override
    public int getArea() {
        return width * height;
    }
}
