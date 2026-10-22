public class AddNode {
   
    class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
        
    }
    public static Node head;
    public static Node tail;
    public static int size;
    

    //Adding Node in Linkedd List
    //1)Add First

    //here there is no need to create a static method since only static methods can be called inside main fumction and ass here we are calling through object of Class
    public void AddFirst(int data){

        //Creating a new node
        Node newNode=new Node(data);
        size++;

        //corner case
        if(head==null){
            head=tail=newNode;
            return;
        }
        //new node next=head
        newNode.next=head;//link
        //head=newnode
        head=newNode;
    }

    //2)Addlast
    public void AddLast(int data){
         Node newNode=new Node(data);
         size++;
        if(head==null){
            head=tail=newNode;
            return;
        }

       
        tail.next=newNode;
        tail=newNode;
    }

    public void AddMiddle(int idx,int data){
       
        if(idx==0){
            AddFirst(data);
            return;
        }
         Node newNode=new Node(data);
         size++;
        Node temp=head;
        int i=0;
        while(i<idx-1){
            temp=temp.next;
            i++;

        }
        //i=idx-1 means temp->prev
         newNode.next=temp.next;
          temp.next=newNode;
    }

    //Printing the linked list
    //As were are traversing kist on basis of head which we already haave no need of parameters
  public void Printlist(){
        Node temp=head;
        if(head==null){
            System.out.println("List is empty!!");
        }
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;

        }
      System.out.println("null");
  }
  public int RemoveFirst(){
    if(size==0){
        System.out.println("The LL is Empty");
        return Integer.MAX_VALUE;
    }else if(size==1){
        int val=head.data;
        head=tail=null;
        size=0;
        return val;
    }
    int val=head.data;
    head=head.next;
    size--;
    return val;            //the value which gets deleted is returned
  }
  public int RemoveLast(){
    if(size==0){
        System.out.println("List is empty!!");
        return Integer.MAX_VALUE;

    }
    if(size==1){
        int value=tail.data;
        head=tail=null;
        size=0;
        return value;
    }
    Node prev=head;
    for(int i=0;i<size-2;i++){
         prev=prev.next;
    }
    int value=tail.data;
    prev.next=null;
    tail=prev;
    size--;
    return value;
  }
  public int IteraativeSearch(int key){
    Node temp=head;
    int i=0;
    while(temp!=null){
     if(temp.data==key){
        return i;
     }
     temp=temp.next;
     i++;

    }
    return -1;
  }



//Delete Nth Node from The End
//This is Seperate function to delete the node from nth position from end by calculating the size of the list
  public void DeleteNthfromEnd(int n){
    int sz=0;
    Node temp=head;
    while(temp!=null){
        temp=temp.next;
        sz++;
    }
    //if head is to be deleted
    if(n==sz){
        head=head.next;
        return;
    }else{
        int i=1;
        int prevNodeidx=sz-n;
        Node prev=head;
        while(i<prevNodeidx){
            prev=prev.next;
            i++;
        }
        prev.next=prev.next.next;
    }


  }





//Check if the list is palindrome or not
public Node findmid(Node head){
    Node slow=head;
    Node fast=head;
    while(fast!=null && fast.next==null){
        slow=slow.next;
        fast=fast.next.next;

    }
    return slow;
}

public boolean isPalindrome(){
    //Corner case
    if(head==null || head.next==null){
        return true;
    }
    //1)Find mmid
    Node mid=findmid(head);
    //2)Reverse the half list
    Node curr=mid;
    Node prev=null;
    Node next;
    while(curr!=null){
        next=curr.next;
        curr.next=prev;
        prev=curr;
        curr=next;
    }

    //3)Check left and right
    Node left=head;
    Node right=prev;
    while(right!=null && left!=null){
        if(left.data!=right.data){
            return false;
        }
        left=left.next;
        right=right.next;
    }
    return true;

}

//Merge two linked list
private Node getmid(Node head){
    Node slow=head;
    Node fast=head.next;
    while(fast!=null && fast.next!=null){
        slow=slow.next;
        fast=fast.next.next;
    }
    return slow;
}
private Node Merge(Node head1,Node head2){
    Node mergelist=new Node(-1);
    Node temp=mergelist;
    while(head1!=null && head2!=null){
         if(head1.data<=head2.data){
            temp.next=head1;
            head1=head1.next;
            temp=temp.next;
         }else{
            temp.next=head2;
            head2=head2.next;
            temp=temp.next;
         }
    }
    while(head1!=null){
         temp.next=head1;
            head1=head1.next;
            temp=temp.next;
    }
    while(head2!=null){
        temp.next=head2;
            head2=head2.next;
            temp=temp.next;
    }
    return mergelist.next;
}

public Node MergeSort(Node head){
    //base case
    if(head==null || head.next==null){
        return head;
    }
    //Find mid
    Node mid=getmid(head);
    //righthalf and left half
    Node rightHead=mid.next;
    mid.next=null;
    Node newLeft=MergeSort(head);//head of left half
    Node newRight=MergeSort(rightHead);//head of righthalf

    //Merge
  return  Merge(newLeft,newRight);
    
}
public void zigzag(){
    //Find mid
    Node slow=head;
    Node fast=head.next;
    while(fast!=null && fast.next!=null){
        slow=slow.next;
        fast=fast.next.next;
    }
    Node mid=slow;
    //left half right half
    Node curr=mid.next;
    mid.next=null;
    Node prev=null;
    Node next;
    while(curr!=null ){
        next=curr.next;
        curr.next=prev;
        prev=curr;
        curr=next;

    }
    //alternate merging
    Node lefthead=head;
    Node righthead=prev;
    //temporary variables
    Node nextL,nextR;
    while(lefthead!=null && righthead!=null){
        nextL=lefthead.next;
        lefthead.next=righthead;
        nextR=righthead.next;
        righthead.next=nextL;

        //updation
        righthead=nextR;
        lefthead=nextL;
    }
}

    public static void main(String args[]){
        AddNode addll=new AddNode();
    // addll.AddLast(1);
    // addll.AddLast(2);
    // addll.AddLast(2);
    // addll.AddLast(0);
    // addll.Printlist();
    // System.out.println(addll.isPalindrome());
    addll.AddFirst(5);
    addll.AddFirst(4);
    addll.AddFirst(3);
    addll.AddFirst(2);
    addll.AddFirst(1);
    addll.Printlist();
   // addll.head=addll.MergeSort(addll.head);
   addll.zigzag();
    addll.Printlist();

    }
}
