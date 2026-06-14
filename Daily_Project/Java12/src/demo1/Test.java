package demo1;

class Animal{
    public String name;
    public int age;
    //静态代码块
    static {
        System.out.println("Animal::static{静态}");
    }
    //实例代码块
    {
        System.out.println("Animal::{实例}");
    }

    public Animal() {
    }

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void eat(){
        System.out.println(this.name+"正在吃饭");
    }
}

class Dog extends Animal{
    public Dog() {
    }

    public Dog(String name, int age) {
        super(name, age);
    }

    //静态代码块
    static {
        System.out.println("Dog::static{静态}");
    }
    //实例代码块
    {
        System.out.println("Dog::{实例}");
    }

    public void bark(){
        System.out.println(this.name+"正在汪汪叫");
    }

    @Override
    public void eat(){
        System.out.println(this.name+"正在吃狗粮");
    }
}

class Cat extends Animal{
    public Cat() {
    }

    public Cat(String name, int age) {
        super(name, age);
    }

    //静态代码块
    static {
        System.out.println("Cat::static{静态}");
    }
    //实例代码块
    {
        System.out.println("Cat::{实例}");
    }

    public void miaomiao(){
        System.out.println(this.name+"正在喵喵叫");
    }

    @Override
    public void eat() {
        System.out.println(this.name+"正在吃狗粮");
    }

}

public class Test {
    public static void main(String[] args) {
        Animal animal=new Dog("圆圆",18);
        animal.eat();

    }

    public static void main1(String[] args) {
        Dog dog = new Dog("圆圆",19);
        dog.bark();
        dog.eat();
        System.out.println("===========");
        Animal animal = new Animal("fafa",18);
        animal.eat();
//        animal.bark();
    }
}
