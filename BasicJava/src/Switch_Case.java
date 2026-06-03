import java.util.Scanner;

public class Switch_Case {
    public static void main(String[] args) {
   /*     cú pháp switch_case:
        switch (<biến cần kiểm tra>)
        {
            case <giá trị 1>: <giá trị 2>;
                break;
            case <giá trị 1>: <giá trị 2>;
                break;
            ....
            default: <câu lệnh mặc định nếu không thỏa các case trên>;
                break;
        }
            Ngoài ra, case cũng có thể dùng lồng vào nhau nếu thực hiện cùng 1 tác vụ */

        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số nguyên bất kì: ");
        int so = sc.nextInt();
        int div = so%2;
        switch (div){
            case 0:
                System.out.println("Số "+so+ " là số chẳn!!!");
                break;
            default:
                System.out.println("Số "+so+ " là số lẻ!!!");
                break;
        }

        System.out.println("Nhập tháng bất kì: ");
        int thang = sc.nextInt();
        switch (thang){
            case 1: case 2: case 3:
                System.out.println("Tháng "+thang+" là quí 1");
                break;
            case 4: case 5: case 6:
                System.out.println("Tháng "+thang+" là quí 2");
                break;
            case 7: case 8: case 9:
                System.out.println("Tháng "+thang+" là quí 3");
                break;
            default:
                System.out.println("Tháng "+thang+" là quí 4");
                break;
        }
    }
}
