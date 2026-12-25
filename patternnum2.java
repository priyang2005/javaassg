public class patternnum2 {
    public static void main(String args[]){
        int k=0;
        for(int i=1;i<=3;i++){
            for(int j=1;j<=i;j++){
                System.out.print(k + "\t");
                k++;
            }
            System.out.println();
        }
        for(int j=9;j>=6;j--){
            System.out.print(j + "\t");
            
        }
        System.out.println();
        k=5;
        for (int i=3;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(k + "\t");
                k--;
            }
            System.out.println();

        }
    }
}
