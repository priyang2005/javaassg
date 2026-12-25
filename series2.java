import java.util.*;
public class series2 {
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int a = sc.nextInt();
    int n= sc.nextInt();
    double s=0.0;
    int sign=1;
    for(int i=1;i<=n;i+=2){
        long fact =1;
        for(int j=1;j<=i;j++){
            fact*=j;
        }
        s+=sign*Math.pow(a,i)/fact;
        sign*=-1;
    }
    System.out.println("Sum of the series: " + s);
    sc.close();
   } 
}
