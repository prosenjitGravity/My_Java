package EnumPractice;


enum Status{
    Running,Failed,Pending,Success
}
enum Laptop{
    Macbook(2000),Pavilion(1000),Helios(),GalaxyBook(1200);

    private int price;

    Laptop() {
        price=1600;
    }

    private Laptop (int price){
        this.price=price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
public class Demo {
    public static void main(String[] args){
        Status status = Status.Success;
        System.out.println("The enum value is   : "+status.ordinal());

        Status [] status1 = Status.values();
        for (Status s : status1) System.out.println(s);

        switch(status){
            case Running:
                System.out.println("the work is Running");
                break;
            case Failed:
                System.out.println("the work is Failed");
                break;
            case Pending:
                System.out.println("the work is Pending");
                break;
            case Success:
                System.out.println("the work is Success");
                break;
            default:
                System.out.println("Something went wrong on the work what is the work status");
        }


        System.out.println(status.getClass().getSuperclass());

        for (Laptop lap : Laptop.values()){
            System.out.println(lap+ "  : "+lap.getPrice());
        }
    }
}
