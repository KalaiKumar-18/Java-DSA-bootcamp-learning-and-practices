package kalai.kumar.vv7DataStructures.iLinkedLists;

public class MergeSort {
    Node head;

    public void insert(int val){
        Node node = new Node(val);
        if(head == null){
            head = node;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = node;
    }
    public void display(){
        Node node = head;
        while(node != null){
            System.out.print(node.value + "->");
            node = node.next;
        }
        System.out.println("NULL");
    }

    public Node sortedLL(Node head){
        if(head == null || head.next == null){
            return head;
        }
        Node mid = getMid(head);
        Node midNext = mid.next;
        mid.next = null;
        Node left = sortedLL(head);
        Node right = sortedLL(midNext);

        Node sortedList = merge(left, right);
        return sortedList;
    }

    public Node merge(Node left, Node right){
        Node dummyHead = new Node();
        Node tail = dummyHead;
        while(left != null && right != null){
            if(left.value < right.value){
                tail.next = left;
                left = left.next;
                tail = tail.next;
            }else{
                tail.next = right;
                right = right.next;
                tail = tail.next;
            }
        }
        tail.next = (left != null) ? left : right;
        return dummyHead.next;
    }

    private Node getMid(Node head){
//        Node midPrev = null;
//        while(head != null && head.next != null){
//            midPrev = (midPrev == null) ? head : head.next;
//            head = head.next.next;
//        }
//        Node mid = midPrev.next;
//        midPrev.next = null;
//        return mid;
        if(head == null) return head;
        Node s = head;
        Node f = head.next;
        while(f != null && f.next != null){
            s = s.next;
            f = f.next.next;
        }
        return s;
    }

    public static class Node{
        int value;
        Node next;

        public Node() {
        }

        public Node(int value) {
            this.value = value;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        MergeSort list = new MergeSort();
        list.insert(4);
        list.insert(2);
        list.insert(1);
        list.insert(3);
        list.insert(5);
        list.insert(6);
        list.display();
        list.head = list.sortedLL(list.head); // time & space complexity is o(n log n)
        list.display();
    }
}
