class Stack implements Cloneable {
	
	public final int CAPACITY = 20000;
	private int[] data;
	private int top;
	
	public Stack() {
		top = -1;
		data = new int[CAPACITY];
	}
	public boolean isEmpty() { return (top == -1); }
	
	public void push(int item) throws Exception
	{
		if (top == CAPACITY-1) throw new Exception("No space left in Stack");
		data[++top] = item;
	}
	
	public int pop() throws Exception
	{
		if (top == -1) throw new Exception("Attempt to access an empty Stack");
		return data[top--];
	}
	
	public int peek() throws Exception
	{
		if (top == -1) throw new Exception("Attempt to access an empty Stack");
		return data[top];
	}
}

class SingleNode
{
	private int data;
	private SingleNode next;
	public SingleNode(int initialData)
    {
	    data = initialData;
	    next = null;
    }
    public int getData() { return data;}
    public SingleNode getNext() { return next;}
    public void setData(int newData) {data = newData;}
    public void setNext(SingleNode newLink) {next = newLink;}
}

class SingleLL
{
	protected SingleNode head;
	protected SingleNode tail;
	protected SingleNode cursor;
	
	public SingleLL(){
		head = null;
		tail = null;
		cursor = null;
	}
	
	public void Insert(int element) {
		SingleNode newNode = new SingleNode(element);
		if (cursor == null) {head = tail = cursor = newNode;}
		else {
			newNode.setNext(cursor.getNext());
			cursor.setNext(newNode); 
			cursor = newNode;//if we advance the cursor
			if (cursor.getNext() == null) tail = cursor;
		}
	}
	public void Delete() {
		if (cursor != tail){
			cursor.setNext(cursor.getNext().getNext());
			if (cursor.getNext() == null) tail = cursor;
		}
	}
	
	
	public boolean advanceCursor() {
		if (cursor != tail) {
			cursor = cursor.getNext();
			return true;
		}
		else
			return false;
	}

	public void resetCursor() {
		cursor = head;
	}
	
	public int listLength() {
		SingleNode nodePtr = head; //No Constructor call? Is this wrong?
		int answer = 0;
		while (nodePtr != null) {
			answer++;
			nodePtr = nodePtr.getNext();
		}
		return answer;
	}
	
	public SingleNode getHead()
	{
		return head;
	}
	
	public boolean isEmpty() {
		return (cursor == null);
	}
	
	public int getNodeData() throws Exception {
		if (cursor == null) throw new Exception("List is Empty"); 
		return (cursor.getData());
	}
	
	public static void PrintList(SingleLL source) throws Exception{
		source.resetCursor();
		if(source.isEmpty()) System.out.println("Empty List");
		System.out.print("Head: ");
		System.out.print(source.getNodeData()+"");
		while(source.advanceCursor())
		{
			System.out.print("->"+source.getNodeData());
		}
		System.out.println(" :Tail");
	}
}

public class RecursiveList
{

	
	public static void PrintBackwardsRecurse(SingleNode source)
	{
		if(source == null) return;
		PrintBackwardsRecurse(source.getNext());
		System.out.print(source.getData()+", ");
	}
	/* 
	//Same functionality as the above method, but without recursion
	public static void PrintBackwardsStack(SingleNode source) throws Exception
	{
		
	}
	*/
	
	
	public static void main(String[] args) throws Exception
	{
		SingleLL temp = new SingleLL();
		temp.Insert(3);
		for(int i = 8; i < 50; i++)
			temp.Insert(i);
		
		temp.PrintList(temp);
		System.out.println("Print Backwards (Recursive):");
		PrintBackwardsRecurse(temp.getHead());
		System.out.println();
		
		System.out.println("Print Backwards (Stack):");
		//PrintBackwardsStack(temp.getHead());
		System.out.println();
		
	}
}