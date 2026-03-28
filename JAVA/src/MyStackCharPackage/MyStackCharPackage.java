package MyStackCharPackage;

class  StackUnderFlowException extends Exception {
	StackUnderFlowException() {
		super("No elements  in stack to pop ");
	}
}

//Stack using Linked-List type character
 class Node{
	char data;
	Node next;
	
	Node(char data){
		this.data=data;
		this.next=null;
	}
}
public class MyStackCharPackage{
	Node top;
	int size;
	public MyStackCharPackage(){
		this.top=null;
		this.size=0;
	}
	public void push(char ch) {
		Node temp=new Node(ch);
		temp.next=top;
		top=temp;
		size++;
	}
	public char pop() throws  StackUnderFlowException{
		if(top==null) {
			throw new StackUnderFlowException();
		}
		char ch=top.data;
		top=top.next;
		size--;
		return ch;
	}
	public int  size() {
		return size;
	}
	
	public char peek() {
		return top.data;
	}
	public boolean isEmpty() {
		return top==null;
	}
}
