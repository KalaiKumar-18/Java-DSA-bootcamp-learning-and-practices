package kalai.kumar.vv7DataStructures.iLinkedLists;

public class CLL {
    private Node head;
    private Node tail;

    public CLL() {
        this.head = null;
        this.tail = null;
    }

    public void insert(int val){
        Node node = new Node(val);
        if(head == null){
            head = node;
            tail = node;
            return;
        }
        tail.next = node;
        node.next = head;
        tail = node;
    }
    public void display(){
        Node node = head;
        if(node != null){
            do{
                System.out.print(node.value + " -> ");
                node = node.next;
            } while(node != head);
        }
        System.out.println("HEAD");
    }

    public void delete(int val){
        Node node = head;
        if(node == null){
            System.out.println("CLL id empty");
            return;
        }
        if(node.value == val){
            head = head.next;
            tail.next = head;
            return;
        }
        while(node.next != head){
            if(node.next.value == val){
                if(node.next == tail){
                    node.next = head;
                    tail = node;
                    return;
                }
                node.next = node.next.next;
                return;
            }
            node = node.next;
        }
        /*
          do{
             Node n = node.next;
             if(n.value == val){
                node.next = n.next;
                break;
             }
             node = node.next;
          }while(node != head);
         */
    }

    private class Node{
        int value;
        Node next;

        public Node(int value) {
            this.value = value;
        }
    }
}
