package queue_example;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BinaryToDecimal {

	public static void main(String[] args) {
		  Queue<Integer> obj=new LinkedList<>();
	        //Is an interface which gets implemented via linked list class.
	        Scanner in=new Scanner(System.in);
	        System.out.println("enter the binary expresion");
            String binary = in.next();
            int sum = 0;
            for(char c : binary.toCharArray()) {
            	obj.add(c-'0');
            }
            
            while(!obj.isEmpty()) {
            	sum += obj.remove()*Math.pow(2, obj.size());
            	
            }
            System.out.println(sum);
	       
	}
}
