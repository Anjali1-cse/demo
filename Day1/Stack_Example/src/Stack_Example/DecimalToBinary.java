package Stack_Example;

import java.util.Scanner;
import java.util.Stack;

public class DecimalToBinary {

	
		 public static void main(String[] args) {
		        Stack<Integer> obj = new Stack<>();
		        Scanner in = new Scanner(System.in);
		        System.out.println("Enter number:");
		        int number = in.nextInt();
		        //till number is not zero %2-->push stack /2-->update number contiunes
		       while(number!=0) {
		    	   obj.push( number %2);
		    	   number = number/2;
		    	   
		       }
		        //till stack not empty pop and print
		        while(!obj.empty())
		        {
		        	 for(int i=obj.size()-1;i>=0;i--)
                         System.out.print(obj.pop());
		        }
		        }

	

}
