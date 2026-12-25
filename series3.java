import java.util.*;
public class series3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int n= sc.nextInt();
        double s=0.0;
        long fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
            s+=(double)a/fact;}
            System.out.println("Sum of the series: " + s);
            sc.close();
        }
     
}
