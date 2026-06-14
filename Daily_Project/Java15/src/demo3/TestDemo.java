package demo3;

abstract class Shape{
    abstract void draw();
}

class Cycle extends Shape{
    @Override
    void draw(){
        System.out.println("圆形");
    }
}

public class TestDemo {

    public static void main(String[] args) {

    }
}
