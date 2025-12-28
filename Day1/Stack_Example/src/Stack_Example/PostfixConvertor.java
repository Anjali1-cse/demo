package Stack_Example;

import java.util.Scanner;
import java.util.Stack;



public class PostfixConvertor {

	public static void main(String[] args) {
		Stack<Character> stack = new Stack();
		String postfix ="";
		Scanner sc  = new Scanner(System.in);
		String input = sc.next();
		StringBuffer sb = new StringBuffer(input);
		for(Character s : input.toCharArray() ) {
		if(s.isLetterOrDigit(s)) 
			postfix+=s;
		  else if (stack.empty()&& s=='(') 
				stack.push(s);
			else if( s==')') {
				postfix+=stack.pop();
				stack.pop();
			}	
		else if (s =='/'||s =='*'||s =='+'|| s=='-') 
			if(!stack.empty() && precedence(s) > precedence(stack.peek())){
				  stack.push(s);
			}else
				while(!stack.empty()) {
					postfix+=s;
				}
		}
			
		

	}

	private static int precedence(char i) {
		// TODO Auto-generated method stub
		switch(i) {
		case '+': return 1;  
		case '-': return 1;
		case '*': return 2;
		case '/': return 2;
		case '^': return 3;
		default: return 0;
		}
		
	}

}
