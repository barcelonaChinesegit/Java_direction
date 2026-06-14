package demo4;

import java.util.Objects;

public class Dog extends Animal implements ISwimming,IRunning{
    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println(this.name+"吃狗粮...");
    }

    public void bark() {
        System.out.println(this.name+"正在汪汪汪叫...");
    }

    @Override
    public void swim() {
        System.out.println(this.name+"正在游泳...");
    }

    @Override
    public void run() {
        System.out.println(this.name+"正在跑步...");
    }

    //@Override
    //public boolean equals(Object obj) {
    //    Dog tmp = (Dog)obj;
    //    return tmp.age==this.age
    //            &&(tmp.name).equals(this.name);
    //}


    @Override
    public int hashCode() {
        return Objects.hash(name,age);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if(!(obj instanceof Dog)){
            return false;
        }

        Dog tmp = (Dog)obj;
        return (tmp.name).equals(this.name)
                &&tmp.age==this.age;
    }
}
