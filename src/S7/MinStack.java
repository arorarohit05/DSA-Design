package S7;

import java.util.Stack;

// push,pop,top,getMin,isemptyy
public class MinStack {

    private Stack<Integer> stack;
    private Stack<Integer> minStack;

    MinStack(){
        this.stack=new Stack<>();
        this.minStack = new Stack<>();
    }


    public  void push(int data){
        stack.push(data);

        if(minStack.isEmpty()){
            minStack.push(data);
        }
        else{
            int currentMin = minStack.peek();
            minStack.push(Math.min(currentMin,data));
        }
    }

    public int pop(){
        if(stack.isEmpty()){
            return -1;
        }
        minStack.pop();
        return  stack.pop();
    }

    public int top(){
        return stack.peek();
    }

    public boolean isEmpty(){
        return stack.isEmpty();
    }

    public int getMin(){
        return minStack.peek();
    }


    static void main() {
        MinStack ms = new MinStack();

        ms.push(-2);
        ms.push(0);
        ms.push(-3);

        System.out.println(ms.getMin());

        ms.pop();
        System.out.println(ms.getMin());
    }
}
