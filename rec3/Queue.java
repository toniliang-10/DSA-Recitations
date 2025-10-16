public class Queue implements Cloneable
{
    private final int MAX_SIZE = 100;
    private int[] buffer;
    private int head;
    private int tail;
    
    public Queue() {head=tail=0; buffer = new int[MAX_SIZE];}
    
    public boolean isEmpty(){return head == tail;}
    
    public void Enqueue(int data) throws Exception
    {
        int nextIndex = (tail+1)%MAX_SIZE;
        if(nextIndex == head) throw new Exception("Queue Full");
        buffer[tail] = data;
        tail = nextIndex;
    }
    
    public int Examine() throws Exception
    {
        if(this.isEmpty()) throw new Exception("Queue Empty");
        return buffer[head];
    }
    
    public int Dequeue() throws Exception
    {
        if(this.isEmpty()) throw new Exception("Queue Empty");
        int retValue = this.Examine();
        head = (head+1)%MAX_SIZE;
        return retValue;
    }
    
    
	public int Pop() throws Exception
    {
		if (this.isEmpty()) throw new Exception("Queue Empty");
		int value = buffer[head];
		head = (head + 1) % MAX_SIZE;
		return value;
    }
    
    public int Peek() throws Exception 
	{
		if (this.isEmpty()) throw new Exception("Queue Empty");
		return buffer[head];
	}
    public void Push(int data) throws Exception 
	{
		int newHead = (head - 1 + MAX_SIZE) % MAX_SIZE;
		if (newHead == tail) throw new Exception("Queue Full");
		head = newHead;
		buffer[head] = data;
	}
	
	//You may assume the following:
	//1) data is the priority (and the head should always be the lowest priority value)
	//2) the data in the Queue is already sorted when this method is called
	public void PriorityEnqueue(int data) throws Exception
	{
		int nextTail = (tail + 1) % MAX_SIZE;
		if (nextTail == head) throw new Exception("Queue Full");
		if (this.isEmpty()) {
			buffer[tail] = data;
			tail = nextTail;
			return;
		}
		int insertPos = head;
		while (insertPos != tail && buffer[insertPos] <= data) {
			insertPos = (insertPos + 1) % MAX_SIZE;
		}
		int cur = tail;
		while (cur != insertPos) {
			int prev = (cur - 1 + MAX_SIZE) % MAX_SIZE;
			buffer[cur] = buffer[prev];
			cur = prev;
		}
		buffer[insertPos] = data;
		tail = nextTail;
	}
	
	//You must assume the following:
	//1) data is the priority (and the value removed should always be the lowest priority value)
	//2) the data in the Queue is NOT necessarily sorted when this method is called
	public int PriorityDequeue() throws Exception
	{
		if (this.isEmpty()) throw new Exception("Queue Empty");
		int minIndex = head;
		int minValue = buffer[head];
		int idx = (head + 1) % MAX_SIZE;
		while (idx != tail) {
			if (buffer[idx] < minValue) {
				minValue = buffer[idx];
				minIndex = idx;
			}
			idx = (idx + 1) % MAX_SIZE;
		}
		int size = (tail - head + MAX_SIZE) % MAX_SIZE;
		int elementsBefore = (minIndex - head + MAX_SIZE) % MAX_SIZE;
		int elementsAfter = size - elementsBefore - 1;
		if (elementsBefore <= elementsAfter) {
			int cur = minIndex;
			while (cur != head) {
				int prev = (cur - 1 + MAX_SIZE) % MAX_SIZE;
				buffer[cur] = buffer[prev];
				cur = prev;
			}
			head = (head + 1) % MAX_SIZE;
		} else {
			int cur = minIndex;
			int lastIndex = (tail - 1 + MAX_SIZE) % MAX_SIZE;
			while (cur != lastIndex) {
				int next = (cur + 1) % MAX_SIZE;
				buffer[cur] = buffer[next];
				cur = next;
			}
			tail = lastIndex;
		}
		if (head == tail) {
			head = tail = 0;
		}
		return minValue;
	}

	
    public static void main(String args[]) throws Exception
    {
		//Feel free to do your own testing here
        System.out.println("Hello World");
    }
}
