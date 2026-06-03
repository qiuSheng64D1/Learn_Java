import java.sql.SQLOutput;
import java.util.Scanner;

public class Java_Baitap5 {
    public static void main(String[] args) {
        // Tính BMI khi biết chiều cao cân nặng

        Scanner x = new Scanner(System.in);
        System.out.print("Nhập chiều cao của bạn: ");
        float cao = x.nextFloat();
        System.out.print("Nhập cân nặng của bạn: ");
        float nang = x.nextFloat();

        double bmi = nang / (Math.pow(cao,2));
        if (bmi < 15 ) {
            System.out.println("Thân hình quá gầy!!!");
        }
        else if (bmi >= 15 && bmi < 16) {
            System.out.println("Thân hình gầy!!!");
        }
        else if (bmi >= 16 && bmi < 18.5) {
            System.out.println("Thân hình hơi gầy!!!");
        }
        else if (bmi >= 18.5 && bmi < 25) {
            System.out.println("Thân hình bình thường!!!");
        }
        else if (bmi >= 25 && bmi < 30) {
            System.out.println("Thân hình hơi béo!!!");
        }
        else if (bmi >= 30 && bmi < 35) {
            System.out.println("Thân hình béo!!!");
        }
        else {
            System.out.println("Thân hình quá béo!!!");
        }
    }
}
