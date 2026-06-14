public class Test2 {
    public static void main(String[] args) {
        Person person1 = new Person("张三", 88);
        //person.name="张三";

        Person person2 = new Person();
        person2.setName("张三");
        System.out.println(person2.getName());
    }
}
