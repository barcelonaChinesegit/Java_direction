public class Test {
    public int aMethod(){
        int i = 0;
        i++;
        return i;
    }
    public static void main(String args[]){
        Test test = new Test();
        test.aMethod();
        int j = test.aMethod();
        System.out.println(j);
    }
}

//public class Test{
//
//    private float f=1.0f;
//
//    int m=12;
//
//    static int n=1;
//
//    public static void main(String args[]){
//
//        Test t=new Test();
//        t.f = 3.0f;
//        System.out.println(t.f);
//    }
//
//}