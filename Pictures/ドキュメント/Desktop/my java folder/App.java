import java.util.LinkedList;

public class App{
  public Node reverseListRecursive(Node head){
    if(head==null||head.next==null){
      return head;
    }
    Node newhead = reverseListRecursive(head.next);
     head.next.next = head;
     head.next = null;
     return newhead;
  }
  public static void main(String[] args) {
    LinkedList<Integer>list2= new LinkedList<>();
    list2.add(1);
    list2.add(2);
    liat2.add(3);
    list2.add(4);
    reverseListRecursive(list2);
    
  }
}