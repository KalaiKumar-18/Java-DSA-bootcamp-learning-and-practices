package kalai.kumar.vv7DataStructures.iLinkedLists;

public class Main {
    public static void main(String[] args) {
//        LL list = new LL();
//        list.insertFirstValue(3);
//        list.insertFirstValue(33);
//        list.insertFirstValue(333);
//        //list.display(); // o(n) time complexity n is the no.of nodes
//        list.insertLast(18); // we have tail extra variable so that we can insert values in o(1) constant
//        // time complexity, if no tail then we should run the while loop until tail is null ,
//        // and we should add last value there, which takes o(n) time complexity
//        list.insert(108,3);
//        list.display();
//        System.out.println(list.deleteFirst());
//        list.display();
//        System.out.println(list.deleteLast());
//        list.display();
//        System.out.println(list.delete(1));
//        list.display();
//        list.find(33);
//        list.find(1000);


//        DLL list = new DLL();
//        list.insertFirst(3);
//        list.insertFirst(33);
//        list.insertFirst(333);
//        list.insertFirst(99);
//        list.display();
//        list.insertLast(18);
//        list.display();
//        list.displayRev();
//        list.insert(99,17);
//        list.display();
//        list.deleteFirst();
//        list.display();
//        list.deleteLast();
//        list.display();
//        list.delete(17);
//        list.display();

//        LL list = new LL();
//        list.insertFirstValue(12);
//        list.insertFirstValue(15);
//        list.insertFirstValue(18);
//        list.insertFirstValue(34);
//        list.display();
//        list.insertRec(17,2);
//        list.display();

//        //Leetcode 83 remove duplicates
//        LL Leet83 = new LL();
//        Leet83.insertFirstValue(4);
//        Leet83.insertFirstValue(4);
//        Leet83.insertFirstValue(3);
//        Leet83.insertFirstValue(2);
//        Leet83.insertFirstValue(1);
//        Leet83.insertFirstValue(1);
//        Leet83.display();
//        Leet83.RemoveDuplicates();
//        Leet83.display();

//        // Leetcode 21 merge two sorted LL
//        LL Leet21First = new LL();
//        Leet21First.insertLast(1);
//        Leet21First.insertLast(3);
//        Leet21First.insertLast(5);
//
//        LL Leet21Second = new LL();
//        Leet21Second.insertLast(1);
//        Leet21Second.insertLast(2);
//        Leet21Second.insertLast(9);
//        Leet21Second.insertLast(14);
//
//        LL ans = LL.merge(Leet21First, Leet21Second);
//        ans.display();

        // Leetcode 141 Is the LL is cycle or not?
//        LL list = new LL();
//        list.insertLast(1);
//        list.insertLast(2);
//        list.insertLast(3);
//        list.insertLast(4);
//        list.insertLast(5);
//        list.insertLast(6);
//        list.insertLast(7);
//        list.insertLast(8);
//        list.display();
//        list.makeCycle(4);
//        //list.display();
//        System.out.println(list.isCycle());
//        // finding the length of the cycle
//        System.out.println(list.cycleLength());
//        // 142 leetcode - find the start of the cycle return the node but here we returned the node value
//        System.out.println(list.findCycleStartNode());


        // 876 Leetcode - find the middle of the Linked List - here we returned node there return the node
        LL list = new LL();
        list.insertLast(5);
        list.insertLast(4);
        list.insertLast(3);
        list.insertLast(2);
        list.insertLast(1);
        //list.insertLast(6);
        list.display();
        System.out.println(list.findMiddle());
    }
}
