import java.util.*;import java.text.*;
public class InputUtil {
    static String nonEmpty(Scanner s,String p){while(true){System.out.print(p);String v=s.nextLine().trim();if(!v.isEmpty())return v;System.out.println("Cannot be empty.");}}
    static int readInt(Scanner s,String p,int min,int max){while(true){System.out.print(p);try{int v=Integer.parseInt(s.nextLine().trim());if(v>=min&&v<=max)return v;}catch(Exception e){}System.out.println("Enter a number from "+min+" to "+max+".");}}
    static double readDouble(Scanner s,String p,double min,double max){while(true){System.out.print(p);try{double v=Double.parseDouble(s.nextLine().trim());if(Double.isFinite(v)&&v>=min&&v<=max)return v;}catch(Exception e){}System.out.println("Enter a valid number.");}}
    static String money(double v){NumberFormat f=NumberFormat.getCurrencyInstance(new Locale("en","IN"));f.setMaximumFractionDigits(0);return f.format(v);}
}
