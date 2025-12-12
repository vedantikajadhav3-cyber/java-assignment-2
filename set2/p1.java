import java.util.Scanner;
class Demo {
   public static void main(String[] args){
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter min value :");
   int n = sc.nextInt(); 
   System.out.println("Enter max value :");
   int m = sc.nextInt();
      for(int i = n; i<=m; i++){
          if(i%2 != 0){
            System.out.print(i + " ");

          }
       }
     }
   }