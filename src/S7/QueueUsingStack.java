package S7;

import java.util.Stack;

public class QueueUsingStack {

    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    // s1    s2
    //
    public void enqueue(int a){
        s1.push(a);
    }

    public int dequeue(){
        if(s2.isEmpty()){
            while (!s1.isEmpty()){
                s2.push(s1.pop());
            }
        }

        return s2.pop();
    }


    // s1.    s2
    static void main() {
        QueueUsingStack queue = new QueueUsingStack();
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);

        System.out.println(queue.dequeue());

        queue.enqueue(50);

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());

    }
}

// 20 30 40
// 20 - fifo
