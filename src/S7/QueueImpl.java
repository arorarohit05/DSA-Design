package S7;

// [60,20,30,40,50 ]
//  0   1  2 3  4
//  r       f
// 2           0
//rear         front
// last        first

public class QueueImpl {
    int arr[];
    int front;
    int rear;
    int capacity;

    QueueImpl(int cap){
        this.capacity = cap;
        this.front = 0;
        this.rear = -1;
        arr = new int[cap];
    }

    public void enqueue(int data){
        if(rear == capacity-1){
            System.out.println("Queue is full");
            return;
        }
        rear++;
        arr[rear] = data;
    }

    public int dequeue(){
        int removed = arr[front];
        front++;
//        if(front>rear){
//            this.front = 0;
//            this.rear = -1;
//        }
        // option 2 -> shift all elements to left
        // optin 3 -> circular queue
        return removed;
    }

    public int peek(){
        return arr[front];
    }

    public boolean isEmpty(){
        return front>rear;
    }


    static void main() {
        QueueImpl queue = new QueueImpl(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println(queue.dequeue());// 10

        System.out.println(queue.peek());

        System.out.println(queue.isEmpty());
    }

}
