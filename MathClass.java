public class MathClass {
    public static void main(String[] args) {
        int result = Math.round(1.1F);
        System.out.println(result);
        int x = (int) Math.ceil((1.1F));
        System.out.println(x);
        int y = (int) Math.floor(1.1F);
        System.out.println(y);
        System.out.println(Math.max(1,2));
        System.out.println(Math.min(2,5));

        double z = Math.random(); //random produces the random values bw 0-1
        System.out.println(z);

        double a = Math.round(Math.random() * 100); // implicit cating
        System.out.println(a); // random values bw 0-100
        
        int b = (int) Math.round(Math.random() * 100); // explicit casting random number in bw 0 - 100 without ftraction
        System.out.println(b);

        int c = (int) Math.random() * 100;
        System.out.println(c); // gives 0 as math.random takes values from 0-1 it convert it into int automatically as 0 then * 100 is zero so use brace for (math.round)
    }
    
}
