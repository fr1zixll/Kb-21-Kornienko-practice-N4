package org.college.ap.practice;
import java.lang.Math;
import java.security.SecureRandom;
public class practice5 {
    public static final double A=3.457;
    public static final double B=3.1;
    public static final double C=2;
    public static void main(){
        //Завдання 1 Варіант 12
        double powA=Math.pow(A-5,2);
        double powB = Math.pow(B+1,2);
        double sqrtB = Math.sqrt(powB);
        double sqrtB3 = Math.pow(sqrtB,3);
        double logA = Math.log(A);
        double X = powA*sqrtB3+logA;

        System.out.println(X);

        double F = -1*B*C;
        double ae = A*Math.E;
        double powAE = Math.pow(ae,F);
        double sinC = Math.sin(C);
        double Y = ae*sinC;

        System.out.println(Y);

        SecureRandom rand = new SecureRandom();
        double x = rand.nextDouble(8.001);
        double a = rand.nextDouble(50);
        double b = rand.nextDouble(50);
        double f =0;

        if (x >=0 && x<5 ){
            f = 2*x+7;
            System.out.println("При х [0,5)"+f);
        }

        else if (x == 5){
            double r = a*x;
            double h = Math.pow(Math.E , r);
            f = 3*h;
            System.out.println("При х=5"+f);
        }
        else if (x >5 && x>8){
            double i = b*x+a;
            f =Math.log(i);
            System.out.println("При х (5,8)"+f);
        }
        System.out.printf("Итог:f(%.3f)=%.5f%n",x,f);
    }
}
