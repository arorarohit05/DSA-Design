package S8;

public class LLScratchImpl {

    class Node{
        int data;
        Node next;

        Node(int val){
            this.data = val;
            this.next = null;
        }
    }

    Node head;


    //      [30,h4j3]-> [20,null]
    //   head |
    private void addNodeAtStarting(int data){
        // linked list in empty
        if(head ==null){
            head = new Node(data);
            return;
        }

        // if list is not empty
        Node newNode = new Node(data);// [30,null]
        newNode.next = head;
        head = newNode;
    }

    public void traverse(Node node){
        Node ptr = node;
        while(ptr!=null){
            System.out.print(ptr.data+"->");
            ptr = ptr.next;
        }
        System.out.println("null");
    }

    public void reverseList(){
        Node prev = null;
        Node curr = head;
        Node next;

        while(curr!=null){
            next = curr.next;// next node- so that it is not lost
            curr.next = prev;// reverse
            prev = curr;
            curr = next;
        }

        head = prev;
    }

    public void deleteKthNodeFromEnd(int k){
        Node ptr1 = head;
        Node ptr2 = head;
        while(k!=0){
            ptr2 = ptr2.next;
            k--;
        }

        while(ptr2.next!=null){
            ptr1 =ptr1.next;
            ptr2 =ptr2.next;
        }

        ptr1.next = ptr1.next.next;

    }

    //// 20->30->50->60->70->80->90->null
    ///               p1
    ///                           p2
    public int middleNode(){
        Node ptr1 = head;//slow
        Node ptr2 = head;//fast
        while(ptr2!=null && ptr2.next!=null){
            ptr1=ptr1.next;
            ptr2=ptr2.next.next;
        }
        return ptr1.data;
    }

    // Floyd's cycle detection algorithm
    // slow = x
    // fast = 2x

    // fast will catch the slow at certain point

    // 1->2->3->4->5->null
    //       s
    //              f
    public boolean isCyclePresent(){
        Node slow = head;
        Node fast = head;

        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){ // only when there is cycle
                return true;
            }
        }

        return false;
    }

    public Node isCyclePresentAndReturnEntryPoint(){
        Node slow = head;
        Node fast = head;

        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){ // only when there is cycle // meeting point
                slow = head;

                while(slow!=fast){
                    slow = slow.next;
                    fast = fast.next;
                }

                return slow; // entry point
            }
        }

        return null;
    }

    public boolean isCircular(){
        Node ptr = head;
        while(ptr.next!=null && ptr.next!=head){
            ptr = ptr.next;
        }
        return ptr.next==head;
    }

    public void makeCircular(){
        Node ptr = head;
        ptr.next.next.next.next.next.next.next = head.next.next;
    }

    //[-1,rjf]-> 10 -> 20->30->40-> 50->  60->70->100null
    //dn                            tail  l1
    //          60->70->100->null
    //          l2

    // dummyNode -> [-1,null]


    // dummy->1->2->3
    //.           tail last node
    public Node mergeSortedLists(Node head1, Node head2){
       Node dummyNode = new Node(-1); // pointing to first node
        //Node head;
       // Node tail;
        Node tail =dummyNode; // last node

        // compare list1 and list2
        // set the head
        // set the tail as head node
        // you dont need to tc of edghe case of head
        Node list1 = head1;
        Node list2 = head2;

        while(list1!=null && list2!=null){
            if(list1.data <= list2.data){
                tail.next = list1;
                list1 = list1.next;
            }
            else{
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }

        if(list1!=null){
            tail.next = list1;
        }
        else{
            tail.next = list2;
        }

        return dummyNode.next;

    }

    static void main() {
        LLScratchImpl list = new LLScratchImpl();
        list.addNodeAtStarting(20);
        list.addNodeAtStarting(30);
        list.addNodeAtStarting(40);
        list.addNodeAtStarting(50);
        list.addNodeAtStarting(60);
        list.addNodeAtStarting(70);
        list.addNodeAtStarting(80);
        list.addNodeAtStarting(90);

        list.traverse(list.head);
        System.out.println(list.middleNode());

        // 90->80->70->60->50->40->30->20->null

        // 90->80->70->60->50->30->20->null
        // k = 3
        // Find kth node from end and delete it
        list.deleteKthNodeFromEnd(3);
        list.traverse(list.head);

        list.reverseList();
        list.traverse(list.head);

        /// print the middle node..
        // 1 2 3 4 5 6
        //
        System.out.println(list.middleNode());

        list.makeCircular();

       // System.out.println(list.isCircular());

        System.out.println(list.isCyclePresent());

        System.out.println(list.isCyclePresentAndReturnEntryPoint().data);


        //l1 10->30->50->null
        //.  h
        //l2 20->40->60->null
        //   h

        // 10->20->30->40->50->60->null

        LLScratchImpl list1 = new LLScratchImpl();
        list1.addNodeAtStarting(50);
        list1.addNodeAtStarting(30);
        list1.addNodeAtStarting(10);

        LLScratchImpl list2 = new LLScratchImpl();
        list2.addNodeAtStarting(60);
        list2.addNodeAtStarting(40);
        list2.addNodeAtStarting(20);
        Node headOfMergedList = list.mergeSortedLists( list1.head,  list2.head); // return the head of merged list
        list.traverse(headOfMergedList);

        // 20->30->50->60->70->80->90->null
        // slow . fast idea
        //ptr1 move 1 step,ptr2 move 2 steps


        // perform anything - u have lost the reference to the head node
    }
}

// addLast
// adding node at a particular postion
// deletefirst
// deletelast
// deleteatparticularposition

//   50->40->30->20->null
// head

// Detect cycle in a linked list
