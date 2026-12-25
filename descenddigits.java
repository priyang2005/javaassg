import java.util.*;
public class descenddigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int num=sc.nextInt();
        int result=0;
        for(int i=9;i>=0;i--) {
            int dup=num;
            while(dup>0){
                int digit=dup%10;
                if(digit==i){
                    result=result*10+digit;
                }
                dup/=10;
            }
        }
        System.out.println("The descending order of digits in " + num + " is " + result);
        sc.close();
    }
}