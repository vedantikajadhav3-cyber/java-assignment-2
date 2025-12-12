class Demo {
   public static void main(String[] args){
   int count=0;
   int squ=0;
    for(int i=1; i<=4; i++){
     for(int j=1; j<=i; j++){
           count++;
           squ=count*count*count;
           System.out.print(squ + " ");
           }
     System.out.println();
       }      
      }
    }