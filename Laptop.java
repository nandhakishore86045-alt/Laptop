import java.util.*;

class Laptop
{
    private String brand;
    private int ram;
    private int price;

    public void getDetails()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter brand: ");
        brand = sc.nextLine();

        System.out.print("Enter RAM (GB): ");
        ram = sc.nextInt();

        System.out.print("Enter price: ");
        price = sc.nextInt();
    }

    public void displayDetails()
    {
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + ram + "GB");
        System.out.println("Price: " + price);
    }
}

class ClassObj7
{
    public static void main(String[] args)
    {
        Laptop l1 = new Laptop();
        Laptop l2 = new Laptop();

        l1.getDetails();
        l2.getDetails();

        l1.displayDetails();
        l2.displayDetails();
    }
}
