import java.util.*;
public class series5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int n= sc.nextInt();
        double s=0.0;
        long fact=1;
        int sign=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
            s+=sign*(fact/Math.pow(a,i));
            sign*=-1;
            
}
        System.out.println("Sum of the series: " + s);
        sc.close();
    }
}
