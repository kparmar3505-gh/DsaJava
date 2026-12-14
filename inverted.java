import java.util.*;

class inhalfpy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        //outer for loop
        for(int i=1; i<=n; i++) {
            //inner for loop
            for(int j=m; j>=i; j--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}