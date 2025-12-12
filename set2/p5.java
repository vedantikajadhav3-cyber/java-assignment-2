import java.util.Scanner;
class Demo {
   public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter value 1 :");
    int n = sc.nextInt();
    System.out.println("Enter value 2 :");
    int m = sc.nextInt(); 
    if(m>n){
       System.out.print("Maximum = " + m);
      }else{
         System.out.print("Maximum = "+ n); 
           }
        }
    }