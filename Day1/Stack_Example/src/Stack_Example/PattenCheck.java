                     package Stack_Example;

import java.util.Scanner;
import java.util.Stack;

public class PattenCheck {
	static boolean Check_Wellness(String Pattern,Stack<Character> obj)
    {
        //read char by char
		for(char c:Pattern.toCharArray())
              if( c =='{'|| c=='['|| c=='(') {
            	  obj.push(c);
            	
              }
              else if (c=='}'|| c==']' || c==')')//if } pop if not empty else return false
              {
                  if(obj.empty())//if empty false
                      return false;
                  else
                      obj.pop();
            
              }
		 return (obj.empty());//end return stack.empty()

       
    }
    public static void main(String[] args) {
        Stack<Character> obj = new Stack<>();
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Pattern:");
        String Pattern = in.next();
        boolean result=Check_Wellness(Pattern,obj);
        System.out.print("\nPattern:"+Pattern+" is:"+result);

	}

}
