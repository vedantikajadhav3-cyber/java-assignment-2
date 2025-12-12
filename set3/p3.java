import java.util.Scanner;
class Demo {
   public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter distance in meter :");
    int n = sc.nextInt();
    System.out.println("Enter time in sec :");
    int m = sc.nextInt(); 
    int velocity = n * m;
    System.out.print("Velocity = "+ velocity + " m/s"); 
           
        }
    }