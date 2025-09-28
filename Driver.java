import java.util.Arrays;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Driver { 
    public static void main(String [] args) throws FileNotFoundException, IOException{ 
        Polynomial p = new Polynomial(); 
        System.out.println(p); 
        double [] c1 = {2,1,2}; 
        int [] e1 = {0,1,2};
        Polynomial p1 = new Polynomial(c1, e1); 
        double [] c2 = {1,1}; 
        int [] e2 = {1,2};
        Polynomial p2 = new Polynomial(c2, e2); 
        Polynomial s = p1.add(p2); 
        System.out.println(Arrays.toString(s.coefficients));
        System.out.println(Arrays.toString(s.exponents));
        Polynomial product = p1.multiply(p2);
        System.out.println(Arrays.toString(product.coefficients));
        System.out.println(Arrays.toString(product.exponents));
        System.out.println("s(0.1) = " + s.evaluate(0.1)); 
        if(s.hasRoot(1))  {
            System.out.println("1 is a root of s"); 
        }
        else {
            System.out.println("1 is not a root of s"); 
        }
        File input = new File("/Users/suhiyinikasim/Desktop/b07lab1/polynomial.txt");
        Polynomial p3 = new Polynomial(input);
        System.out.println(Arrays.toString(p3.coefficients));
        System.out.println(Arrays.toString(p3.exponents));
        double[] c3 = {1,1,1};
        int[] e3 = {0,1,2};
        Polynomial p4 = new Polynomial(c3,e3);
        p4.saveToFile("newpoly");

    } 
} 
