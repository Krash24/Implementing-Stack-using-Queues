package isusq;
import java.util.LinkedList;
import java.util.Queue;
// In this leetcode problem, we are executing stack functions with a queue data structure.
public class MyStack {
	private Queue<Integer> queue; // queue data structure
	
	public MyStack() { // class constructor for the MyStack class
		queue = new LinkedList<>(); // we store our queue in a linked list for efficient add and remove operations.
	} 
	
	public void push(int x) { // we add the element in the stack.
		queue.add(x); // at the same time,we add the element in the queue.
		for(int i = 1; i <queue.size(); i++) { // when we add the second element in the stack and queue array.
			queue.add(queue.remove()); // we deque(remove) the front element in the queue and enqueue(add) it to the back of the array.
		}
	} 
	
	public int pop() { // when we pop(remove) an element from the stack.
		return queue.remove(); // we also remove the element from the queue.
	} 
	
	public int top() {
		return queue.peek(); 
	} 
	
	public boolean empty() { // if the stack is empty,
		return queue.isEmpty(); // then the queue is empty.
	}
	
	public static void main(String[]args) {
		MyStack stack = new MyStack(); 
		stack.push(1); 
		stack.push(2); 
		System.out.println(stack.top()); // returns 2
		stack.pop(); 
		System.out.println(stack.pop()); // returns 1
		System.out.println(stack.empty()); // returns false
	}
}
