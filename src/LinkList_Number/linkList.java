package LinkList_Number;
/*class Node{
    int val;
    Node next;
    Node(int val){
        this.val =val;
    }
}*/
public class linkList {
    public  static void display(Node  head){
        Node temp = head;
        while (temp!=null){
            System.out.println(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
     Node a = new Node(10);
     Node b = new Node(20);
     Node c= new Node(25);
     Node d = new Node(35);
     Node e = new Node(45);
     Node f = new Node (50);
     a.next =b;
     b.next =c;
     c.next =d;
     d.next =e;
     e.next =f;
     display(a);
    }

}
/* private static int get(Node head , int idx){
Node temp =head;
for(int i =1;i<=idx;i++){
    temp = temp.next;
        }
return temp.val;*/
