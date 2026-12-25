public class series6{
    public static void main(String[] args) {
        double s=1.0;
        for(int i=2;i<=9;i++){
            long numfact=1,denfact=1;
            for(int j=1;j<=i;j++){
                numfact*=j;
            }
            denfact=numfact*(i+1);
            s+=(double)numfact/denfact;
        }
        System.out.println("Sum of the series: " + s);
    }
}