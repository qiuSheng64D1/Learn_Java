import java.util.Scanner;

public class Java_Baitap11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a number to select:");
        System.out.println("    1. Search by name");
        System.out.println("    2. Search by author");
        System.out.println("    3. Search by publisher");
        System.out.println("    4. Search by title");
        System.out.print("    Number: ");
        int so = sc.nextInt();
        switch (so){
            case 1:
                System.out.println("Searching by name...");
                break;
            case 2:
                System.out.println("Searching by author...");
                break;
            case 3:
                System.out.println("Searching by publisher...");
                break;
            case 4:
                System.out.println("Searching by title...");
                break;
            default:
                System.out.println("Error!!!");
                break;
        }
    }
}
