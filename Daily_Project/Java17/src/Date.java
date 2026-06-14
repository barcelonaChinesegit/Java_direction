public class Date {
    public int year;
    public int month;
    public int day;

    public Date(int year, int month, int day){
        this.year=year;
        this.month=month;
        this.day=day;
    }

    public void Print(){
        System.out.println(this.year+"-"+this.month+"-"+this.day);
    }

    public Date(int year) {
        this.year = year;
    }

    public static void main(String[] args) {
        Date d = new Date(1,2,3);
        d.Print();
    }
}
