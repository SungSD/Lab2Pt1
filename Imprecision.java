/** Javadoc Description
 * @Sunghyun Hwang, gtairobot@gmail.com
 * @version 15.7.1
 * @since 2/15/2026 //BlueJ (Sunghyun Hwang, v15.7.1)
 */
public class Imprecision
{
    public static void main(String[] args)
    {
        double x = 12345.6789e200, y, z;

        y = 1.0 / x;
        z = x * y;

        System.out.println("The value of x is: " + x);
        System.out.println("The value of y is: " + y);
        System.out.println("The value of z (x*y) is: " + z);
        System.out.println("The value of 1 - z is: " + (1.0 - z));
    } 
} 