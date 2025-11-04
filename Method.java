import java.util.Scanner;

public class Method {
    public static int add(int a,int b){
        return a+b;
    }
    public static int subtract(int a,int b){
        return a-b;
    }
    public static long multiple(int a,int b){
        return a*b;
    }
    public static double divide(int a,int b){
        return (double)a/b;
    }
    public static int max(int a,int b,int c){
        if(a>b && a>c)
            return a;
        else if(b>a && b>c)
            return b;
        else
            return c;
    }
    public static boolean prime(int n){
        int c=0;
        for(int i=2;i<=n/2;i++){
            if(n%2==0)
                c++;
        }
        if(c==0)
            return true;
        else
            return false;
    }

        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.println("enter input a");
            int a=sc.nextInt();
            System.out.println("enter input b");
            int b=sc.nextInt();
            System.out.println("enter input c");
            int c=sc.nextInt();

            int sum=add(a,b);
            System.out.println("sum is "+sum);

            int sub=subtract(a,b);
            System.out.println("subtract is "+sub);

            long mul=multiple(a,b);
            System.out.println("multiplication is "+mul);

            double div=divide(a,b);
            System.out.println("divide is "+div);

            int d=max(a,b,c);
            System.out.println("maximum is "+d);

            System.out.println("enter number");
            int n=sc.nextInt();
            boolean p=prime(n);
            System.out.println("prime is "+p);
        }
    }

