package queue_example;

import java.util.Scanner;

public class CircularQueue {

	int front, rare,MaxSize,queue[],count=0;
    void create_queue(int size)
    {
        MaxSize=size;
        rare = -1;
        front = 0;
        queue=new int[MaxSize];
       
    }
    
    void enqueue(int data)
    {
        rare = (rare +1)% MaxSize;
        queue[rare]=data;
        count++;
    }
   
    boolean is_full()
    {
        
        return(count==MaxSize);
    }
    
    int dequeue()
    {
       count--;
       front = (front+1)%MaxSize;
      
        return(queue[front])  ;
      
    }


    boolean is_empty()
    {
     
        return(count==0);
    }
   
    void print_queue()
    {
    	int i  = front;
    	int c =0;
    	
    	while (c<count) {
    		System.out.print(queue[i]+" ,");
    		
    		i=(i+1)%MaxSize;
    		c++;
    	}
        
            
    }
	public static void main(String[] args) {
		CircularQueue obj=new CircularQueue();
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

