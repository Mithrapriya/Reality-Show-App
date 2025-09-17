class Node
{
    int data;
    Node Next;
    Node(int data)
    {
        this.data=data;

    }
}
  class SinglyLinkedList
  {
    Node head,tail; 
     public void  insert(int data)
     {
    Node n=new Node(data);
     if(head==null)
     {
        head=n;
        tail=n;
     }
     else
     {
        tail.Next=n;
        tail=n;
     }
     }
     public void insertBeg(int data) //  Inserting at the beginning
     {
        Node n=new Node(data);
        n.Next=head;
        head=n;
     }
     public void insertAt(int pos,int data) //Inserting at the Specified position
     {
        Node n=new Node(data);
        Node temp=head;
        for(int i=0;i<pos-1;i++)
        {
            temp=temp.Next;
        }
         n.Next=temp.Next;
         temp.Next=n;
     }
     public void deleteBeg(){
        
        Node temp=head;
        head=head.Next;
        temp.Next=null;
     }

     public void deleteEnd(){
        Node temp=head;
        while ((temp!=null)) {
            temp=temp.Next;
        }
        tail=temp;
        tail.Next=null;

     }
     public void deleteAt(int pos){
        Node temp=head;
         for(int i=0;i<pos-1;i++)
        {
            temp=temp.Next;
        }
        temp.Next=temp.Next.Next;

     }
     public void diaplay()   // Display the entire Linked List
     {
        Node temp=head;
        while(temp!=null)
        {
            System.out.println(temp.data);
            temp=temp.Next;
        }
     }
   
}
public class LinkedList 
{
    public static void main(String[] args)
    {
SinglyLinkedList l=new SinglyLinkedList();
   l.insert(10);
   l.insert(20);
   l.insert(30);
   l.insertBeg(5);
   l.insertAt(2,15);
      l.diaplay();

   l.deleteBeg();
   System.out.println("\n");
   l.diaplay();

    }
}
