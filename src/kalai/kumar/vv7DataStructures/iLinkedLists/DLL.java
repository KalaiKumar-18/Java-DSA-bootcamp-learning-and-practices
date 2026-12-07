package kalai.kumar.vv7DataStructures.iLinkedLists;

public class DLL {
    private Node head;
    int size = 0;
    private Node last;


    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if(head != null){
            head.prev = node;
        }
        head = node;
        size++;
    }

    public void display() {
        Node node = head;
        //Node last = null;
        while (node != null) {
            System.out.print(node.value + " -> ");
            last = node;
            node = node.next;
        }
        System.out.println("END");
    }

    public void displayRev(){
        System.out.println("Print in Reverse: ");
        while(last != null){
            System.out.print(last.value+" -> ");
            last = last.prev;
        }
        System.out.println("START");
    }

    public void insertLast(int val){
        Node node = new Node(val);
        Node temp = head;
//        if(head == null){
//            insertFirst(val);
//            return;
//        }
        if(head == null){
            node.prev = null;
            head = node;
            return;
        }
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = node;
        node.prev = temp;
        node.next = null;
//        while(temp != null){
//            if(temp.next == null){
//                temp.next = node;
//                node.prev = temp;
//                node.next = null;
//                return;
//            }
//            temp = temp.next;
//        }
        size++;
    }

    public Node find(int val){
        Node node = head;
        while(node != null){
            if(node.value == val){
                return node;
            }
            node = node.next;
        }
        return null;
    }
    public void insert(int after, int val){
        Node p = find(after);
        if(p == null){
            System.out.println("Does not exist ");
            return;
        }
        Node node = new Node(val);
        node.next = p.next;
        node.prev = p;
        p.next = node;
        if(node.next != null){
            node.next.prev = node;
        }
        size++;
    }

    public void deleteFirst(){
        if(head == null){
            System.out.println("DLL is empty");
            return;
        }
        if(head.next == null){
            head = null;
            return;
        }
        head = head.next;
        head.prev = null;
        size--;
    }
    public void deleteLast(){
        Node node = head;
        while(node.next.next != null){
            node = node.next;
        }
        node.next = null;
        size--;
    }
    public void delete(int val){
        Node node = head;
        if(node.value == val){
            if(node.prev == null){
                deleteFirst();
                return;
            }
        }
        while(node != null){
            if(node.next == null){
                deleteLast();
                return;
            }
            if(node.next.value == val){
                node.next = node.next.next;
                node.next.prev = node;
                return;
            }
            node = node.next;
        }
        size--;
    }

    private class Node{
        private int value;
        private Node next;
        private Node prev;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next, Node prev) {
            this.value = value;
            this.next = next;
            this.prev = prev;
        }
    }
}
