import java.util.Scanner;

public class Java_Baitap10 {
    public static void main(String[] args) {
    //Nhập điểm tb, xếp loại hs dùng 3 ngôi
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập điểm trung bình của bạn: ");
        float diem = sc.nextFloat();
        String xeploai = (diem > 10) ? "":
               ((diem >= 8) ? "giỏi":
               ((diem < 8 && diem >= 6.5) ? "khá":
               ((diem < 6.5 && diem >= 5) ? "trung bình":"yếu")));
        String output = (diem > 10) ? "Điểm không hợp lệ": "Bạn xếp loại " + xeploai;
        System.out.println(output);
    }
}
