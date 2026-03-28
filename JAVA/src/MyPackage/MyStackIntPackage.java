package MyPackage;

class  StackUnderFlowException extends Exception {
	StackUnderFlowException() {
		super("No elements  in stack to pop ");
	}
}

class Node {
	int data;
	Node next;

	Node(int data) {
		this.data = data;
		this.next = null;
	}
}

public class MyStackIntPackage {
	public Node top;
	int size;

	public MyStackIntPackage() {
		this.top = null;
		this.size = 0;
	}

	public void push(int ele) {
		Node temp = new Node(ele);
		temp.next = top;
		top = temp;
		size++;
	}

	public int pop() throws StackUnderFlowException {
		if (top == null) {
			throw new StackUnderFlowException();
		}
		int ele = top.data;
		top = top.next;
		size--;
		return ele;
	}

	public int size() {
		return size;
	}

	public int peek() {
		return top.data;
	}

	public boolean isEmpty() {
		return top == null;

	}
}



