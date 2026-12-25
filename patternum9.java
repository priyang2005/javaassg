public class patternum9 {
    public static void main(String args[]){
        int n=5;
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j + "\t");
            }
            int spaces=2*(n-i);
            for(int s=1;s<=spaces;s++){
                System.out.print("\t");
            }
            int start=(i<n)?(10-i):6;
            for(int j=start;j<=9;j++){
                System.out.print(j + "\t");
            }
            System.out.println();
        }
        for(int i=2;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j + "\t");
            }
            System.out.println();
        }
        for(int i=2;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j + "\t");
            }
            int spaces=2*(n-i);
            for(int s=1;s<=spaces;s++){
                System.out.print("\t");
            }
            int start=(i<n)?(10-i):6;
            for(int j=start;j<=9;j++){
                System.out.print(j + "\t");
            }
            System.out.println();
        }
    }
}
