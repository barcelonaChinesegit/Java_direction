package demo1;

class Shape{
    void draw(){}
}

class Rect extends Shape{
    @Override
    void draw(){
        System.out.println("矩形");
    }
}

class Triangle extends Shape{
    @Override
    void draw() {
        System.out.println("三角形");
    }
}

class Cycle extends Shape{
    @Override
    void draw() {
        System.out.println("圆形");
    }
}

public class Test {
    public static void main(String[] args) {

    }
}
