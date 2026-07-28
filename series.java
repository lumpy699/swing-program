import java.util.Scanner;
public class series
{
    public static void main (String args[]){
         Scanner sc = new Scanner(System.in);
         System.out.println("engter int number ");
         int num,c; 
         num=sc.nextInt(); 
          int n=51;
          c=1;
         while(c<=n) {
            System.out.print(num+"\t");
         num=num+10;  
        c++;
        }
    }
}