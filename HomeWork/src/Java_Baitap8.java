import java.util.Scanner;

public class Java_Baitap8 {
    public static void main(String[] args) {
        //Giải phương trình bật 2
        Scanner A = new Scanner(System.in);
        System.out.println("Phương trình bậc 2 có dạng ax^2 + bx + c = 0");
        System.out.print("Hãy nhập giá trị a: ");
        float a = A.nextFloat();
        System.out.print("Hãy nhập giá trị b: ");
        float b = A.nextFloat();
        System.out.print("Hãy nhập giá trị c: ");
        float c = A.nextFloat();

        double denta = Math.pow(b,2) - 4*a*c;

        if (denta < 0){
            System.out.println("Phương trình vô nghiệm");
        }
        else if (denta == 0){
            double x = -(b / (2*a));
            System.out.println("Phương trình có 2 nghiệm kép: x1 = x2 = "+x);
        }
        else {
            double x1 = (-b + Math.sqrt(denta))/2*a; // sqrt : căn bật 2, abs : giá trị tuyệt đối
            double x2 = (-b - Math.sqrt(denta))/2*a;
            System.out.println("Phương trình có 2 nghiệm phân biệt:");
            System.out.println("x1 ="+x1+ " và x2 ="+x2);
        }
    }
}
