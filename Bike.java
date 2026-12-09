import java.util.*;

class Bike
{
    private String brand;
    private int cc;
    private int price;

    public void getDetails()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter bike brand: ");
        brand = sc.nextLine();

        System.out.print("Enter CC: ");
        cc = sc.nextInt();

        System.out.print("Enter price: ");
        price = sc.nextInt();
    }

    public void displayDetails()
    {
        System.out.println("Brand: " + brand);
        System.out.println("CC: " + cc);
        System.out.println("Price: " + price);
    }
}

class ClassObj8
{
    public static void main(String[] args)
    {
        Bike b1 = new Bike();
        Bike b2 = new Bike();

        b1.getDetails();
        b2.getDetails();

        b1.displayDetails();
        b2.displayDetails();
    }
}
