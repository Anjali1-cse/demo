package queue_example;

import java.util.Scanner;

public class PriorityQueue {
	int front, rare,MaxSize,queue[];
    void create_queue(int size)
    {
        MaxSize=size;
        rare = -1;
        front = 0;
        queue=new int[MaxSize];
    }
    
    void enqueue(int data)
    {
        
        queue[++rare]=data;
        for (int i = front; i <= rare; i++) {
            for (int j = i + 1; j <= rare; j++) {
                if (queue[i] < queue[j]) {
                    int temp = queue[i];
                    queue[i] = queue[j];
                    queue[j] = temp;
                }
            }
        }
    }
   
    boolean is_full()
    {
        
        return(rare==MaxSize-1);
    }
    
    int dequeue()
    {
       
        return(queue[front++]);
    }


    boolean is_empty()
    {
     
        return(front>rare);
    }
   
    void print_queue()
    {
        for(int i=front;i<=rare;i++)
            System.out.print(queue[i]+" ,");
    }
	public static void main(String[] args) {
		Queue_Class obj=new Queue_Class();
        Scanner in=new Scanner(System.in);
        System.out.println("Enter size of queue:");
        int size=in.nextInt();
        int choice=0;
        obj.create_queue(size);
        do
        {
            System.out.print("\nQueue Menu");
            System.out.print("\n----------");
            System.out.print("\n1.enqueue");
            System.out.print("\n2.dequeue");
            System.out.print("\n3.Print");
            System.out.print("\n0.Exit");
            System.out.print("\n:");
            choice=in.nextInt();
            switch (choice) {
                case 1:
                    if (!obj.is_full())//not full
                    {
                        System.out.print("\nEnter Data:");
                        int data=in.nextInt();
                        obj.enqueue(data);
                        System.out.print("\n"+data+" pushed");
                    }
                    else
                        System.out.print("\n queue Full");
                    break;
                case 2:
                    if (!obj.is_empty())//not empty
                    {
                        System.out.print("\n"+obj.dequeue()+" is poped..");
                    }
                    else
                        System.out.print("\nQueue Empty");
                    break;
               
                case 3:
                    if (!obj.is_empty())//not empty
                    {
                        System.out.print("\nQueue has:\n");
                        obj.print_queue();
                    }
                    else
                        System.out.print("\nQueue Empty");
                    break;
                case 0:
                    System.out.print("\n Thanks for using the code.");
                    break;
                default:
                    System.out.print("\nWrong Choice given.");
                    break;

            }
        }while(choice!=0);

	}

}
