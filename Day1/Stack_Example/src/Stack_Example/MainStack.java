package Stack_Example;

import java.util.Scanner;

public class MainStack {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;
        Stack_Class stack = new Stack_Class();

        do {
            System.out.println("\n--- STACK MENU ---");
            System.out.println("1 - Create Stack");
            System.out.println("2 - Check Is Full");
            System.out.println("3 - Push");
            System.out.println("4 - Check Is Empty");
            System.out.println("5 - Pop");
            System.out.println("6 - Display Stack");
            System.out.println("7 - Peek");
            System.out.println("0 - Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter stack size: ");
                    int size = sc.nextInt();
                    stack.create_stack(size);
                    break;

                case 2:
                    System.out.println("Is Full: " + stack.is_full());
                    break;

                case 3:
                    if (!stack.is_full()) {
                        System.out.print("Enter value: ");
                        int value = sc.nextInt();
                        stack.push(value);
                        System.out.println(value +" scussfully push");
                    } else {
                        System.out.println("Stack is full");
                    }
                    break;

                case 4:
                    System.out.println("Is Empty: " + stack.is_empty());
                    break;

                case 5:
                    if (!stack.is_empty()) {
                        System.out.println( stack.pop() +" scussfully pop");
                    } else {
                        System.out.println("Stack is empty");
                    }
                    break;

                case 6:
                	if (!stack.is_empty()) {
                    stack.print_stack();
                	} else {
                        System.out.println("Stack is empty");
                    }
                	break;

                case 7:
                	 if (!stack.is_empty()) {
                    System.out.println("Peek element: " + stack.peek());
                	 } else {
                         System.out.println("Stack is empty");
                     }
                	 break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        
    }
}
