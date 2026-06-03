public class Java_Baitapvehinh {
    public static void main(String[] args) {
        // Hình (a)
        System.out.println("Hình A");
        for (int i=1; i<=4; i++){
            for (int j=1; j<=4; j++){
                System.out.print("*"+"\t");
            }
            System.out.println(""+"\t");
        }
        System.out.println("\n");

        // Hình (b)
        System.out.println("Hình B");
        for (int i=1; i<=4; i++){
            for (int j=1; j<=4; j++){
                if (i==1 || i==4 || j==1 || j==4) {
                    System.out.print("*"+"\t");
                }
                else {
                    System.out.print(" "+"\t");
                }
            }
            System.out.println(" ");
        }
        System.out.println("\n");

        // Hình (c)
        System.out.println("Hình C");
        for (int i=1; i<=4; i++){      //i là tọa độ cột hay chỉ số hàng
            for (int j=1; j<=i; j++) {  //j là tọa độ hàng hay chỉ số cột
                System.out.print("*" + "\t");
            }
            System.out.println("");
        }
        System.out.println("\n");

        // Hình (D)
        System.out.println("Hình D");
        for (int i=1; i<=4; i++){
            for (int j=1; j<=4; j++){
                if (j==1 || i==4 || j==i) {
                    System.out.print("*" + "\t");
                }
                else {
                    System.out.print(" "+"\t");
                }
                System.out.print("");
            }
            System.out.println("\n");
        }
        System.out.println("Hình E");

    }
}
