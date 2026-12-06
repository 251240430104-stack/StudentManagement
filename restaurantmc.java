import java.util.Scanner;

class RestaurantDetails
{
    String name;
    String food;
    int price;

    RestaurantDetails()
    {
        name = "Unknown";
        food = "Not Selected";
        price = 0;
    }

    RestaurantDetails(String n, String f, int p)
    {
        name = n;
        food = f;
        price = p;
    }

    double calculateBill(int quantity)
    {
        return price * quantity;
    }

    double calculateBill(int quantity, double discount)
    {
        double total = price * quantity;
        return total - (total * discount / 100);
    }

    void display()
    {
        System.out.println("Customer Name: " + name);
        System.out.println("Food Item: " + food);
        System.out.println("Food Price: " + price);
    }
}

public class Restaurant
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Food Item: ");
        String food = sc.nextLine();

        System.out.print("Enter Food Price: ");
        double price = sc.nextInt();

        RestaurantDetails r1 = new RestaurantDetails();

        RestaurantDetails r2 =
            new RestaurantDetails(name, food, price);

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter Discount Percentage: ");
        double discount = sc.nextDouble();

        System.out.println("\nDefault Constructor:");
        r1.display();

        System.out.println("\nNo-Argument Constructor:");
        RestaurantDetails r3 = new RestaurantDetails();
        r3.display();

        System.out.println("\nParameterized Constructor:");
        r2.display();

        System.out.println("\nTotal Bill: "
                + r2.calculateBill(quantity));

        System.out.println("Discounted Bill: "
                + r2.calculateBill(quantity, discount));

        sc.close();
    }
}