public class patternum6 {
    public static void main(String args[]){
        int n=5;
        for(int i=1;i<=n;i++){
            for(int s=1;s<i;s++){
                System.out.print("\t");
            }
            for(int j=i;j<=n;j++){
                System.out.print(j + "\t");
            }
            System.out.println();
        }
        for(int i=n-1;i>=1;i--){
            for(int s=1;s<i;s++){
                System.out.print("\t");
            }
            for(int j=i;j<=n;j++){
                System.out.print(j + "\t");
            }
            System.out.println();
        }
    }
}
