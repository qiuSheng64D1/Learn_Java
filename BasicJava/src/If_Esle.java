import javax.annotation.processing.SupportedAnnotationTypes;
import java.util.Scanner;

public class If_Esle {
    public static void main(String[] args) {
    /*    Cú pháp:
        if ( điều kiện )
            <Đúng>
        [else
            <Sai> ]

        Chú ý :
        - Else có hoặc không đều được  */
        Scanner point = new Scanner(System.in);
        System.out.print("Nhập điểm của bạn: ");
        double diem = point.nextDouble();

        if (diem >= 5 && diem <= 10) {
            System.out.println("Passed!!!");
        }
        else if (diem > 10) {
            System.out.println("Error!!!");
        }
        else {
            System.out.println("Loser");
        }
    }
}
