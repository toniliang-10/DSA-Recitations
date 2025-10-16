import java.util.*;

class DoubleNode extends SingleNode
{
	private DoubleNode prev;
	public DoubleNode(int initialData)
    {
        super(initialData);
	    prev = null;
    }
    public DoubleNode getPrev() { return prev;}
    public void setPrev(DoubleNode newLink) {prev = newLink;}
}

public class DoubleLL extends SingleLL
{
	private DoubleNode bidirectionalCursor;
	
	public DoubleLL() { super(); bidirectionalCursor = null;}
	
	
	public DoubleLL(SingleLL oldList) throws Exception
	{
		oldList.resetCursor();
		if(oldList.isEmpty())
		{
			head = tail = cursor = null;
			bidirectionalCursor = null;
		}
		else
		{
			bidirectionalCursor= new DoubleNode(oldList.getNodeData());
			bidirectionalCursor.setPrev(null);
			head =(SingleNode)bidirectionalCursor;//CAST REQUIRED?
			while(oldList.advanceCursor())
			{
				DoubleNode temp = new
				DoubleNode(oldList.getNodeData());
				//______BLANK 3________ (all links)
				bidirectionalCursor.setNext(temp);
				temp.setPrev(bidirectionalCursor);
				bidirectionalCursor = temp;
			}
		tail = bidirectionalCursor; //CAST REQUIRED?
		tail.setNext(null);
		bidirectionalCursor = (DoubleNode)head; //CAST REQUIRED?
		cursor = (DoubleNode)head; //CAST REQUIRED?
		}
	}

	// Override Insert method to create DoubleNode objects
	@Override
	public void Insert(int element) {
		DoubleNode newNode = new DoubleNode(element);
		if (cursor == null) {
			head = tail = cursor = newNode;
			bidirectionalCursor = newNode;
		} else {
			newNode.setNext(cursor.getNext());
			cursor.setNext(newNode); 
			// Set the prev link for the new node
			newNode.setPrev((DoubleNode)cursor);
			// Set the prev link for the node after the new node (if it exists)
			if (newNode.getNext() != null) {
				((DoubleNode)newNode.getNext()).setPrev(newNode);
			}
			cursor = newNode;
			bidirectionalCursor = newNode;
			if (cursor.getNext() == null) tail = cursor;
		}
	}

	// Override addNewHead method to create DoubleNode objects
	@Override
	public void addNewHead(int element) {
		DoubleNode newNode = new DoubleNode(element);
		newNode.setNext(head);
		// fix prev link of old head if it exists
		if (head != null) {
			((DoubleNode)head).setPrev(newNode);
		}
		head = newNode;
		if (tail == null) {
			tail = head;
			bidirectionalCursor = newNode;
		}
		cursor = head;
		bidirectionalCursor = newNode;
	}

	// Override isEmpty method to check head instead of cursor
	@Override
	public boolean isEmpty() {
		return (head == null);
	}

	
	public void resetCursorToBack() {
		bidirectionalCursor = (DoubleNode)tail;
		cursor = bidirectionalCursor;
	}
	
	public boolean regressCursor() {
		if (bidirectionalCursor != head) {
			bidirectionalCursor = bidirectionalCursor.getPrev();
			cursor = bidirectionalCursor;
			return true;
		}
		else {
			// When we reach the head, set cursor to head
			cursor = head;
			return false;
		}
	}
	/*
	If the List is empty print: "Empty List"
	Otherwise print: "Tail: " + <first value> + "->" + ... + <last value> + " :Head"
	*/
	public static void PrintListBackwards(DoubleLL source) throws Exception
	{
		source.resetCursorToBack();
		if(source.isEmpty()) {
			System.out.println("Empty List");
			return;
		}
		System.out.print("Tail: " + source.getNodeData());
		while(source.regressCursor()){
			System.out.print("->" + source.getNodeData());
		}
		System.out.println(" :Head");
	}
	
	//The new DoubleLL should have the n largest nodes in the SAME ORDER as the original SingleLL
	// (remove duplicates beyond n using a multiset of top values)
	public static DoubleLL TopNodes(SingleLL source, int n) throws Exception
	{
		DoubleLL result = new DoubleLL();
		if (source == null || n <= 0) return result;

		// Determine length and copy values into an array
		int m = source.listLength();
		if (m == 0) return result;

		int[] values = new int[m];
		source.resetCursor();
		for (int i = 0; i < m; i++) {
			values[i] = source.getNodeData();
			if (i < m - 1) source.advanceCursor();
		}

		if (n >= m) {
			for (int i = 0; i < m; i++) result.Insert(values[i]);
			return result;
		}

		// Sort a copy to find the threshold (nth-largest)
		int[] sorted = new int[m];
		for (int i = 0; i < m; i++) sorted[i] = values[i];
		Arrays.sort(sorted); // ascending
		int threshold = sorted[m - n];

		// Count how many are strictly greater than threshold
		int gt = 0;
		for (int i = m - 1; i >= 0; i--) {
			if (sorted[i] > threshold) gt++;
			else break;
		}
		int needEq = n - gt; // number of threshold-equals to include

		// Preserve original order, include > threshold; include == threshold up to needEq
		for (int i = 0; i < m; i++) {
			int v = values[i];
			if (v > threshold) {
				result.Insert(v);
			} else if (v == threshold && needEq > 0) {
				result.Insert(v);
				needEq--;
			}
		}

		return result;
	}

	public static void main(String args[]) throws Exception
	{
		//test PrintList
		DoubleLL testList = new DoubleLL();
		testList.Insert(1);
		testList.Insert(2);
		testList.Insert(3);
		PrintList(testList);
	}

	// prints a DoubleLL head->tail (same format as SingleLL)
	public static void PrintList(DoubleLL source) throws Exception{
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

	// (Deprecated duplicate removed; see TopNodes implementation above.)
}
