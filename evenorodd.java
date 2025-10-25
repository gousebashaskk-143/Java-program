// Even or odd Program 
// with using modulus and Without modulus

import java.util.Scanner;
public class evenorodd {
    public  static void main(String [] args){
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter a Number ");
      int num = sc.nextInt();
      
       // if(num%2==0 )
       if((num & 1) == 0) {
            System.out.println("even");        
        }else{
            System.out.println("odd");
        }
    }
}
