import java.util.Scanner;
class Demo {
   public static void main(String[] args){
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter value 1 :");
   int n = sc.nextInt(); 
   System.out.println("Enter value 2 :");
   int m = sc.nextInt();
   System.out.println("Enter value 3 :");
   int o = sc.nextInt();
   if(o<n && o<m){
      System.out.println("Minimum : "+o);
     }else if(n<m && n<o){
        System.out.println("Minimum : "+n);
       }else{
         System.out.println("Minimum : "+m);
       }
     }
   }