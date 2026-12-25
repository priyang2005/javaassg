import java.util.*;
public class series8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        double s=0.0;
        for(int i=10;i>=2;i--){
            long fact=1;
            for(int j=1;j<=i-1;j++){
                fact*=j;
            }
            s+=Math.pow(a,i)/fact;
        }
        System.out.println("Sum of the series: " + s);
        sc.close();
    }

}
