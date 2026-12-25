import java.util.*;
public class primefibonnaci {
    public static boolean isprime(int num){
        if(num<=1){
            return false;
        }
        for(int i=2;i<=Math.sqrt(num);i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=0,b=1,c;
        System.out.print("The prime Fibonacci numbers between 100 and 10000 are: ");
        while(a<=10000){
           if(a>=100 && isprime(a)){
               System.out.print(a + " ");
           }            
           c=a+b;
           a=b;
           b=c;
        }
        sc.close(); 
    }
}