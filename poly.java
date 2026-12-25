public class poly {
    public static void main(String[] args) {
        double a=1,b=-25,c=144;
        double d=(b*b-4*a*c);
        System.out.println("The roots of the quadratic equation are: ");
        if (d>=0) {
            double root1=(-b+Math.sqrt(d))/(2*a);
            double root2=(-b-Math.sqrt(d))/(2*a);
            if (root1>=0)
                System.out.println("x = " + Math.sqrt(root1) + ", x = " + (-Math.sqrt(root1)));
            if (root2>=0)
                System.out.println("x = " + Math.sqrt(root2) + ", x = " + (-Math.sqrt(root2)));
}
    }
}
