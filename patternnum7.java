public class patternnum7{
    public static void main(String args[]){
        int n=5;
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j + "\t");
            }
            int spaces=2*(n-1);
            for(int s=1;s<=spaces;s++){
                System.out.print("\t");
            }
            for(int j=i;j>=1;j--){
                System.out.print(j + "\t");
            }
            System.out.println();
        }
    }
}