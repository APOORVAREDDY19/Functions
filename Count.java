import java.util.*;
public class Count{
    public static void main(String[] args) {
       Scanner scanner=new Scanner(System.in);
       int n=scanner.nextInt();
       int r=0;
       int s=0;
       while(n!=0){
        r=n%10;
        s=s+r;
        n=n/10;
       }
       System.out.println(s);
    }
}