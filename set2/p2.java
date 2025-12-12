import java.util.Scanner;
class Demo {
   public static void main(String[] args){
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter value :");
   int n = sc.nextInt(); 
   System.out.println("Enter value :");
   int m = sc.nextInt();
   System.out.println("Before swap :" + n + " " + m );
   int swap = n;
        n = m;
        m = swap;
   System.out.println("After swap :" + n + " " + m );
     }
   }