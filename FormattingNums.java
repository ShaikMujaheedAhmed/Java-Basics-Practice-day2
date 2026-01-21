import java.text.NumberFormat;

public class FormattingNums {
    public static void main(String[] args){
        NumberFormat percent = NumberFormat.getPercentInstance();
        String results = percent.format(0.1);
        System.out.println(results);
    }
    

    
}
