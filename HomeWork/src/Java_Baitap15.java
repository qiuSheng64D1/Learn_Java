public class Java_Baitap15 {
    public static void main(String[] args) {
    //  Tìm những số chia hết cho 3 từ 10 đến 50
        // Cách 1
        int a = 10;
        while (a>=10 || a<=50){
            if (a%3==0){
                System.out.print(a+" ");
            }
            a++;
            if (a==50){
                break;
            }
        }

        // Cách 2
        for (int n=10;n<=50;n++){
            if (n%3==0){
                System.out.println(n+" chia hết cho 3 !!!");
            }
        }
    }
}
