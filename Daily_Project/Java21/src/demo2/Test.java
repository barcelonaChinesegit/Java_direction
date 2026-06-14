package demo2;

public class Test {
    public static void drawmap(IShape iShape){
        iShape.draw();
    }

    public static void main(String[] args) {
        //IShape iShape = new IShape();
        IShape iShape1 = new Rect();
        IShape iShape2= new Cycle();
        drawmap(iShape1);
        drawmap(iShape2);
    }
}
