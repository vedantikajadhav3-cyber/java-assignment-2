import java.util.Scanner;
class Demo {
   public static void main(String[] args){
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter value :");
   int num = sc.nextInt(); 
   System.out.print(" Perfect Divisors of " + num + " are :" );
      for(int i = 2; i<=100; i++){
          if(num%i==0){
            System.out.print(i + " ");

          }
       }
     }
    }