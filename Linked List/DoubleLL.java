public class DoubleLL {
    class Node{
        int data;
        Node next;
        Node prev;
    public Node(int data){
        this.data=data;
        this.next=null;
        this.prev=null;
    }
    }
    public static Node head;
    public static Node tail;

    public void AddFirst(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=tail=newnode;
            return;
        }
        newnode.next=head;
        head.prev=newnode;
        head=newnode;
    }
    public void AddLast(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=tail=newnode;
            return;
        }
     
        
        tail.next=newnode;
        newnode.prev=tail;
        tail=newnode;
    }
    public void RemoveFirst(){
         if(head==null){
            System.out.println("List  is empty");
            return;
         }
         head=head.next;
         head.prev=null;

    }
     public void Printlist(){
        Node temp=head;
        if(head==null){
            System.out.println("List is empty!!");
        }
        while(temp!=null){
            System.out.print(temp.data+"<->");
            temp=temp.next;

        }
      System.out.println("null");
  }


  //Reverse a doubly linked list
  public void reverse(){
    Node curr=head;
    Node prev=null;
    Node next;
    while(curr!=null){
        next=curr.next;
        curr.next=prev;
        curr.prev=next;
        prev=curr;
        curr=next;
    }
    head=prev;
  }

    public static void main(String args[]){
        DoubleLL dll=new DoubleLL();
        dll.AddFirst(3);
        dll.AddFirst(2);
        dll.AddFirst(1);
        dll.Printlist();
        dll.AddLast(4);
        dll.Printlist();
       // dll.RemoveFirst();
        dll.Printlist();
        dll.reverse();
        dll.Printlist();


    }
}
