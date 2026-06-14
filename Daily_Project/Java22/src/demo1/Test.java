package demo1;

import java.util.Arrays;
import java.util.Objects;

class Student implements Comparable<Student>{
    public String name;
    public int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public int compareTo(Student o) {
        //1.按照年龄比较
        if(this.age>o.age){
            return 1;
        }else if (this.age == o.age){
            return 0;
        }else {
            return -1;
        }
        //2.按照姓名比较
        //return this.name.compareTo(o.name);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return age == student.age && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}

public class Test {
    public static void main(String[] args) {
        Student student1 = new Student("zhangsan",10);
        Student student2 = new Student("lisi",19);
        Student student3 = new Student("zhangsan",10);
        System.out.println(student1.equals(student2));
        System.out.println(student1.equals(student3));
    }

    public static void main4(String[] args) {
        Student[] students = new Student[3];
        students[0]=new Student("zhangsan",10);
        students[1]=new Student("lisi",19);
        students[2]=new Student("wangwu",8);

        System.out.println(Arrays.toString(students));

        NameComparator nameComparator = new NameComparator();
        Arrays.sort(students,nameComparator);
        System.out.println(Arrays.toString(students));

        AgeComparator ageComparator = new AgeComparator();
        Arrays.sort(students,ageComparator);
        System.out.println(Arrays.toString(students));

    }

    public static void mySort(Comparable[] comparables) {
        for (int i = 0; i < comparables.length - 1; i++) {
            boolean change = false;
            for (int j = 0; j < comparables.length - i - 1; j++) {
                if (comparables[j].compareTo(comparables[j + 1]) > 0) {
                    Comparable tmp = comparables[j];
                    comparables[j] = comparables[j + 1];
                    comparables[j + 1] = tmp;
                    change = true;
                }
            }
            if (!change) {
                break;
            }
        }
    }

    public static void main3(String[] args) {
        Student[] students = new Student[3];
        students[0]=new Student("zhangsan",10);
        students[1]=new Student("lisi",19);
        students[2]=new Student("wangwu",8);
        //System.out.println(Arrays.toString(students));
        //Arrays.sort(students);
        //System.out.println(Arrays.toString(students));
        System.out.println(Arrays.toString(students));
        mySort(students);
        System.out.println(Arrays.toString(students));
    }

    public static void main2(String[] args) {
        Student student1 = new Student("zhangsan",10);
        Student student2 = new Student("lisi",19);
        //System.out.println(student1<student2);
        System.out.println(student1.compareTo(student2));
    }

    public static void main1(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println(a < b);
    }
}
