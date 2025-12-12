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
   if(n<o && m<o){
      System.out.println("Maximum : "+o);
     }else if(m<n && o<n){
        System.out.println("Maximum : "+n);
       }else{
         System.out.println("Maximum : "+m);
       }
     }
   }