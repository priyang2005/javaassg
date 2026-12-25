public class patternnum4 {
    public static void main(String args[]){
        int n=5;
        for(int i=1;i<=n;i++){
            int num=2*i-1;
            for(int s=1;s<=n-i;s++){
                System.out.print("\t");
            }
            for(int j=1;j<=num;j++){
                System.out.print(num + "\t");
            }
            System.out.println();
        }
        for(int i=n-1;i>=1;i--){
            int num=2*i-1;
            for(int s=1;s<=n-i;s++){
                System.out.print("\t");
            }
            for(int j=1;j<=num;j++){
                System.out.print(num + "\t");
            }
            System.out.println();
        }
}
}