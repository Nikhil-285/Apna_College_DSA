public class ReverseList {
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

      public void AddFirst(int data){

        //Creating a new node
        Node newNode=new Node(data);
        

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
    public void Rev(){
        Node prev=null;
        Node curr=head;
        Node next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr; 
            curr=next;
        }
        //IMPORTANT step
        head=prev;
    }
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
    public static void main(String args[]){
        ReverseList rl=new ReverseList();
        rl.AddFirst(5);
        rl.AddFirst(4);
        rl.AddFirst(3);
        rl.AddFirst(2);
        rl.AddFirst(1);
        rl.Printlist();
        rl.Rev();
        rl.Printlist();



    }
}
