package kalai.kumar.vv7DataStructures.iLinkedLists;
/*
 Arrays - not a continuous memory allocation, fixed size
  LL - not fixed, in heap memory values are not in fixed position, they are connected by pointers
       like arrows so if we add new value it will just add with an arrow at last but not creating a new array
       with double size and copying the values
 */
public class LL {
    private Node head;
    private Node tail;//this extra variable helps constant time rather than o(n) time while inserting last element
    private int size;
    public LL() {
        this.size = 0;
    }
    public void insertFirstValue(int value){
        Node node = new Node(value);
        node.next = head;
        head = node;
        if(tail == null){
            tail = head;
        }
        //size++; or
        size += 1;
    }
    public int deleteFirst(){
        int val = head.value;
        head = head.next;
        if(head == null){
            tail = null;
        }
        size--;
        return val;
    }
    public void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.value+" -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }
    public void insert(int value, int index){
        if(index ==  0){
            insertFirstValue(value);
            return;
        }
        if(index == size){
            insertLast(value);
            return;
        }
        Node temp = head;
        for (int i = 1; i < index; i++) {
            temp = temp.next;
        }
        Node node = new Node(value,temp.next);
        temp.next = node;
        size++;
    }
    public void insertLast(int value){
        if(tail == null){
            insertFirstValue(value);
            return;
        }
        Node node = new Node(value);
        tail.next = node;
        tail = node;
        size++;
    }
    public int deleteLast(){
        if(size <= 1){
            return deleteFirst();
        }
        Node secondLast = get(size - 2);
        int val = tail.value;
        tail = secondLast;
        tail.next = null;
        return val;
    }
    public int delete(int index){
        if(index == 0){
            return deleteFirst();
        }
        if(index == size-1){
            return deleteLast();
        }
        Node prev = get(index-1);
        int val = prev.next.value;
        prev.next = prev.next.next;
        return val;
    }
    public Node find(int value){
        Node node = head;
        while(node != null){
            if(node.value == value){
                return node;
            }
            node = node.next;
        }
        return null;
    }
    public void findVal(int value){
        Node node = head;
        int val = -1;
        while(node != null){
            if(node.value == value){
                val++;
                System.out.println(val);
                return;
            }
            val++;
            node = node.next;
        }
        System.out.println("Invalid value");
    }
    public Node get(int index){
        Node node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }


    // insert using recursion

    public void insertRec(int val, int index){
        head = insertRec(val,index,head);
    }
    private Node insertRec(int val,int index, Node node){
        if(index == 0){
            Node temp = new Node(val, node);
            size++;
            return temp;
        }
        node.next = insertRec(val, index-1, node.next);
        return node;
    }


    //Q83 Leetcode Remove duplicates from the sorted Linked List
    public void RemoveDuplicates(){
        // if(node == null) return node;
        // ListNode head = node;
        // at last return head; like in recursion insert
        // remove size--, remove tail part 2 line and instead of void add ListNode
        // these are changes we should make in leetcode site
        Node node = head;
        while(node.next != null){
            if(node.value == node.next.value){
                node.next = node.next.next;
                size--;
            }else{
                node = node.next;
            }
        }
        tail = node;
        tail.next = null;
    }


    //Q21 Merge two sorted Linked Lists
    public static LL merge(LL first, LL second){
        Node f = first.head;
        Node s = second.head;
        LL ans = new LL();
        while(f != null && s != null){
            if(f.value < s.value){
                ans.insertLast(f.value);
                f = f.next;
            }else{
                ans.insertLast(s.value);
                s = s.next;
            }
        }
        while(f != null){
            ans.insertLast(f.value);
            f = f.next;
        }
        while(s != null){
            ans.insertLast(s.value);
            s = s.next;
        }
        return ans;
    }


    //fast and slow pointer - space complexity is constant 0(1)
      //time complexity is 0(n) for both the normal and cyclic linked list since they won't run in loop
    //141 Leetcode - Is the LL is cycle or not?
    public boolean isCycle(){
        Node fast = head;
        Node slow = head;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast == slow){
                return true;
            }
        }
        return false;
    }
    public void makeCycle(int val){
        Node node = head;
        while(node != null){
            if(node.next == null){
                node.next = find(val);
                return;
            }
            node = node.next;
        }
    }


    // Another question - Find the length of the cycle
    public int cycleLength(){
        Node f = head;
        Node s = head;
        while(f != null && f.next != null){
            f = f.next.next;
            s = s.next;
            if(f == s){
                Node temp = s;
                int length = 0;
                do {
                    temp = temp.next;
                    length++;
                }while (temp != f);
                return length;
            }
        }
        return 0;
    }



    // 142 Leetcode - find the node where the cycle starts
    public int findCycleStartNode(){
        // finding the length
        Node fast = head;
        Node slow = head;
        int length = 0;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast == slow){
                length = cycleLengthForFindStartNode(slow);
                break;
            }
        }
        // find the start node
        Node first = head;
        Node second = head;
        if(length == 0){
            return 0;
        }
        // placing second in the LL at Cycle's length
        while(length > 0){
            second = second.next;
            length--;
        }
        // moving f and s one by one to find the start node
        while(first != second){
            first = first.next;
            second = second.next;
        }
        return second.value; // or return first;
    }
    public int cycleLengthForFindStartNode(Node head){
        Node f = head;
        Node s = head;
        while(f != null && f.next != null){
            f = f.next.next;
            s = s.next;
            if(f == s){
                Node temp = s;
                int length = 0;
                do {
                    temp = temp.next;
                    length++;
                }while (temp != f);
                return length;
            }
        }
        return 0;
    }



    // 202 Leetcode - Whether the given number is happy or not ?
    public static boolean isHappy(int n){
        int f = n;
        int s = n;
        do {
            s = findSquare(s);
            f = findSquare(findSquare(f));
        } while (s != f);
        if(s == 1){
            return true;
        }
        return false;
    }
    public static int findSquare(int n){
        int ans = 0;
        while(n != 0){
            int rem = n % 10;
            ans = ans + rem * rem;
            n = n/10;
        }
        return ans;
    }



    // 876 Leetcode - find the middle of the Linked List
    public int findMiddle(){
        Node f = head;
        Node s = head;
        while(f != null && f.next != null){
            s = s.next;
            f = f.next.next;
        }
        return s.value;
    }





    private class Node{
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        public Node() {
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }





    public static void main(String[] args) {
        // 202 Leetcode - find whether the number is happy or not?
        System.out.println(isHappy(5));
    }
}
