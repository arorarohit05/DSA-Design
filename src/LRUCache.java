import java.util.HashMap;
import java.util.Map;

public class LRUCache {

    Node head;
    Node tail;


    //.  [.   next]. ->   [    ]
    class Node{
        // data
        int key;
        int value;

        Node prev;
        Node next;

        Node(int key, int value){
            this.key = key;
            this.value = value;
        }
    }

    // cache
    int capacity;
    Map<Integer, Node> map;

    LRUCache(int cap){
        this.capacity = cap;

        map = new HashMap<>();

        head = new Node(-1,-1);
        tail = new Node(-1,-1);

        head.next=tail;
        tail.prev= head;
    }

    // linked list
    //  null<-[ -1,-1] ->1 A,B,C <-[ -1,-1] -> null
    //          head                tail


    // [null, 1,10, next]

    // hashmap
    // empty

    //         [prev.  [data]     next]


    // get
    // put

    // 1,40

    // 1,60

    public int get(int key){
        if(!map.containsKey(key)){
            return -1;
        }

        Node node = map.get(key);

        // making it most recently
        remove(node);
        addfront(node);

        return node.value;
    }
    public void put(int key, int value){
        //already present
        // new

        if(map.containsKey(key)){
            Node node = map.get(key);
            node.value = value;

            // most recently used
            remove(node);
            addfront(node);// most recently
            return;
        }

        Node node = new Node(key, value);  //node ->   [null, 1,10, null]
        map.put(key,node);
        addfront(node);

        if(map.size() > capacity){
            Node lru = tail.prev;// rmeovbe the last node, least recently used node

            remove(lru);
            map.remove(lru.key);
        }
    }
    // a b c
    //.  n
    public void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    //

    // head [-1,-1]-> D  <-A B C tail[-1,-1]
    // D
    public void addfront(Node node){
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    static void main() {
        LRUCache cache = new LRUCache(2);
        cache.put(1,10);
        cache.put(1,40);
        cache.put(2,30);

        System.out.println(cache.get(1)); // 10

        cache.put(3,30);

        System.out.println(cache.get(2));
    }
}

// 1,10
