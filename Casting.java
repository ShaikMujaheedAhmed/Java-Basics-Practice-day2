public class Casting {
    public static void main(String[] args) {
        // implicit casting
        // byte > short > int> long> float >double
        short x = 1;
        int y = x + 2; // java type caste x as x in short is less size than int then java create a unkown varible in int and copy x value;
        System.out.println(y);
        double z = 1.1;
        double a = z + 1;
        System.out.println(z);

        //double b = 2;
        //int c = b + 1; this cannot be happen as per rules

        // explicit casting
        double d = 1.1;
        int e = (int)d + 2; // we use (int) to convert double to integer

        String f = "1.1";
        double g = Double.parseDouble(f) + 1; // use rapper classes double  ,in that we use refernce called parseDouble or any other which take string and return Double or anyother type
        System.out.println(g);

    }
    
}
