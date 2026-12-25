import java.util.*;
public class series1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter value of a: ");
        double a = sc.nextDouble();
        System.out.print("Enter value of r: ");
        int n= sc.nextInt();
        double s=1.0;
        long fact=1;
        for(int i=2;i<=n;i++){
            fact=fact*i;
            for(int j=1;j<=i;j++){
                fact*=j;

            }
            s+=Math.pow(a,i)/fact;
        }
        System.out.println("Sum of the series: " + s);
        sc.close();
    }
}
