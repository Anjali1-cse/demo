package tree_example;

import java.util.Scanner;

public class Tree_Class
{
    Node root;

    void insert(Node r,Node n)//r is root/parent  n is new node
    {
        if(root==null)//first node
            root=n;
        else
        {
            if(n.data<r.data)//left
            {
                if(r.left==null)
                    r.left=n;
                else
                    insert(r.left,n);//go to left and explore
            }
            else
            {
                if(r.right==null)
                    r.right=n;
                else
                    insert(r.right,n);//go to right and explore
            }

        }
    }
    void inorder(Node r)
    {
        if(r!=null)//LPR
        {
            inorder(r.left);//L
            System.out.print(r.data+",");//P
            inorder(r.right);//R
        }
    }
    void preorder(Node r)
    {
        if(r!=null)//PLR
        {
        	
            System.out.print(r.data+",");//P
            preorder(r.left);//L
            preorder(r.right);//R
            
        }
    }
    void postorder(Node r)
    {
        if(r!=null)//LRP
        {
        	postorder(r.left);//L
        	postorder(r.right);//R
            System.out.print(r.data+",");//P
            
        }
    }
    int count_node(Node r)
    {
        if(r==null)
            return 0;
        else
            return 1+count_node(r.left)+count_node(r.right);
    }
    int count_node_leaf(Node r)
    {
    	if(r==null)
            return 0;
        else if(r.left==null && r.right==null )
            return 1;
    	return  count_node_leaf(r.left) +  count_node_leaf(r.right);
    }
    int sum_node(Node r)
    {
        if(r==null)
            return 0;
        else
            return r.data+sum_node(r.left)+sum_node(r.right);
    }
    
     int depth_count(Node r) {
    	  if(r==null)
              return 0;
          else
        	  if( count_node(r.left) > count_node(r.right)) {
        		  return count_node(r.left);
        	  }
              return count_node(r.right);
     }
    public static void main(String[] args) {
        Tree_Class t=new Tree_Class();
        t.insert(t.root,new Node(10));
        t.insert(t.root,new Node(20));
        t.insert(t.root,new Node(5));
        t.insert(t.root,new Node(15));
        t.insert(t.root,new Node(30));
       
        Scanner sc = new Scanner(System.in);
        int ch=0;
        do {
        	System.out.println("Tree menu:");
        	System.out.println("1: inorder");
        	System.out.println("2: preorder");
        	System.out.println("3: postorder");
        	System.out.println("4: Tree value");
        	System.out.println("5: Count_Node");
        	System.out.println("6: Count_Leaf Node");
        	System.out.println("7: depth of tree");
        	System.out.println("0: Exist");
        	  ch= sc.nextInt();
        	
        	switch(ch) {
        	
        	case 1:   System.out.print("\nInorder:");
        		      t.inorder(t.root);
        	           break;
        	case 2:    System.out.print("\nPreorder:");
        		        t.preorder(t.root);      break;
        	case 3:  System.out.print("\nPostorder:");
        		       t.postorder(t.root);   break;
        	
        	case 4:  t.sum_node(t.root); break;
        	case 7:  t.depth_count(t.root);break;
        	case 0:  System.out.println("existing...");break;
        	
        	default: System.out.println("invlaid choice");
        	
        	}
        }while(ch != 0);
       
                
    }
}

