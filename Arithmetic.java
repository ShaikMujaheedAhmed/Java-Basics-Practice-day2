public class Arithmetic {
    public static void main(String[] args) {
        double result = (double)10 / (double)3 ;
        System.out.println(result);
        int x = 1;
        //x++; //++x both we can use to increment or decrement
        int y = ++x;// we get x2 y2 if we use x++ we get x2 y1
        x += 2; // incement by 2 use "- / *" to perform arithmatic ops 
        System.out.println(x);
        System.out.println(y);
        int z = 10 + 3 * 2; //order of opretors (),(*,/),+,-
        System.out.println(z);
 
    }
    
}
// */-+-%