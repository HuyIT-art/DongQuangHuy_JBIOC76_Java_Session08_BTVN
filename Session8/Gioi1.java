package Session8;
import java.text.DecimalFormat;
public class Gioi1 {
    public class CurrencyConverter{
        public static double rate;

        public static void setRate(double r){
            if(r<=0){
                System.out.println("Dữ liệu không hợp lệ!");
                return;
            }
            rate = r;
        }
        public static double getRate(){
            return rate;
        }
        public static double toUSD(int vnd){
            if(vnd < 0){
                System.out.println("Số tiền không hợp lệ!");
                return 0;
            }
            return vnd/rate;
        }
        //Format USD (2 chữ số thập phân)
        public static String formatUSD(double usd) {
            DecimalFormat df = new DecimalFormat("#,##0.00");
            return df.format(usd);
        }
    }
    public static void main(String[] args){
        Gioi1 g = new Gioi1();
        CurrencyConverter.setRate(24000);
        int vnd = 480000000;
        double usd = CurrencyConverter.toUSD(vnd);
        System.out.println("VND:"+vnd);
        System.out.println("USD:"+ CurrencyConverter.formatUSD(usd));
    }
}
