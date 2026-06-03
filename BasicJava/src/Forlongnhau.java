public class Forlongnhau {
    public static void main(String[] args) {
        for (int i=0; i<=9; i++){      //i là tọa độ cột hay chỉ số hàng
            for (int j=0; j<=9; j++){  //j là tọa độ hàng hay chỉ số cột
                System.out.print(i+""+j+"\t" );
            }
            System.out.println("");
        }

        System.out.println("");
        System.out.println("");
        System.out.println("");
        // vẽ chữ
        for (int i=0; i<=9; i++){      //i là tọa độ cột hay chỉ số hàng
            for (int j=0; j<=9; j++){  //j là tọa độ hàng hay chỉ số cột
                if (j==0 || j==9 || i==j){
                    System.out.print("*"+"\t");
                }
                else {
                    System.out.print(" "+"\t");
                }
            }
            System.out.println("");
        }

        System.out.println("\n");

        //vẽ hình vuông
        for (int i=0; i<=5; i++){      //i là tọa độ cột hay chỉ số hàng
            for (int j=0; j<=5; j++){  //j là tọa độ hàng hay chỉ số cột
                if (j==0 || j==5 || i==0 || i==5){
                    System.out.print("*"+"\t");
                }
                else {
                    System.out.print(" "+"\t");
                }
            }
            System.out.println("");
        }
        System.out.println("\n");

        for (int i=1; i<=7; i++){      //i là tọa độ cột hay chỉ số hàng
            for (int j=1; j<=i; j++){  //j là tọa độ hàng hay chỉ số cột
                if (j==1 || i==7 || i>=j){
                    System.out.print("*"+"\t");
                }
                else {
                    System.out.print(" "+"\t");
                }
            }
            System.out.println("");
        }

        System.out.println("\n");
        for (int i=0; i<=5; i++){      //i là tọa độ cột hay chỉ số hàng
            for (int j=0; j<=i; j++){  //j là tọa độ hàng hay chỉ số cột
                System.out.print("*"+"\t");
            }
            System.out.println("");
        }
    }
}
