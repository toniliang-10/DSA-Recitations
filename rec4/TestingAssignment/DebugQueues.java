interface Queue
{
    public void enqueue (int item) throws Exception;
    public int dequeue () throws Exception;
    public int examine () throws Exception;
    public int size();
}

class Queue0 implements Queue
{
    private final int MAX_SIZE = 100;
    private int cap = 100;
    private int[] buffer;
    private int head;
    private int tail;
    
    public Queue0() {head=tail=0; buffer = new int[MAX_SIZE];}

    public Queue0(int capacity) {head=tail=0; buffer = new int[capacity]; cap = capacity;}
    
    public boolean isEmpty(){return head == tail;}

    public int size(){return (tail - head + cap) % cap;}
    
    public void enqueue(int data) throws Exception
    {
        int nextIndex = (tail+1)%cap;
        if(nextIndex == head) throw new Exception("Queue Full");
        buffer[tail] = data;
        tail = nextIndex;
    }
    
    public int examine() throws Exception
    {
        if(this.isEmpty()) throw new Exception("Queue Empty");
        return buffer[head];
    }
    
    public int dequeue() throws Exception
    {
        if(this.isEmpty()) throw new Exception("Queue Empty");
        int retValue = this.examine();
        head = (head+1)%cap;
        return retValue;
    }
}

class Queue1 implements Queue
{
    QueueAme local;

    Queue1(int capacity){local = new QueueAme();}
    public int examine() {return local.examine();}
    public int dequeue() {return local.dequeue();}
    public void enqueue(int ele) {local.enqueue(ele);}
    public int size() {return local.size();}
}

class Queue2 implements Queue
{
    QueueOmk local;

    Queue2(){local = new QueueOmk(4);}
    public int examine() {return local.examine();}
    public int dequeue() {return local.dequeue();}
    public void enqueue(int ele) {local.enqueue(ele);}
    public int size() {return local.size();}
}

class Queue3 implements Queue
{
    QueueVig local;

    Queue3(){local = new QueueVig();}
    public int examine() {return local.examine();}
    public int dequeue() {return local.dequeue();}
    public void enqueue(int ele) {local.enqueue(ele);}
    public int size() {return local.size();}
}

class Queue4 implements Queue
{
    QueueKas local;

    Queue4(){local = new QueueKas();}
    public int examine() {return local.examine();}
    public int dequeue() {return local.dequeue();}
    public void enqueue(int ele) {local.enqueue(ele);}
    public int size() {return local.size();}
}

class Queue5 implements Queue
{
    QueueHar1 local;

    Queue5(){local = new QueueHar1();}
    public int examine() {return local.examine();}
    public int dequeue() {return local.dequeue();}
    public void enqueue(int ele) {local.enqueue(ele);}
    public int size() {return local.size();}
}

class Queue6 implements Queue
{
    QueueHar2 local;

    Queue6(){local = new QueueHar2();}
    public int examine() {return local.examine();}
    public int dequeue() {return local.dequeue();}
    public void enqueue(int ele) {local.enqueue(ele);}
    public int size() {return local.size();}
}

class Queue7 implements Queue
{
    QueueHar3 local;

    Queue7(){local = new QueueHar3();}
    public int examine() {return local.examine();}
    public int dequeue() {return local.dequeue();}
    public void enqueue(int ele) {local.enqueue(ele);}
    public int size() {return local.size();}
}

class Queue8 implements Queue
{
    QueueHar4 local;

    Queue8(int size){local = new QueueHar4();}
    public int examine() {return local.examine();}
    public int dequeue() {return local.dequeue();}
    public void enqueue(int ele) {local.enqueue(ele);}
    public int size() {return local.size();}
}


public class DebugQueues {

    //DUT = new Queue1();
    public static void TestQueueNum1(Queue DUT) throws Exception
    {

    }

    //DUT = new Queue2(4);
    public static void TestQueueNum2(Queue DUT) throws Exception
    {

    }

    //DUT = new Queue3();
    public static void TestQueueNum3(Queue DUT) throws Exception
    {

    }

    //DUT = new Queue4(); HINT: (capacity starts at 4 and automatically resizes)
    public static void TestQueueNum4(Queue DUT) throws Exception
    {

    }

    //DUT = new Queue5();
    public static void TestQueueNum5(Queue DUT) throws Exception
    {

    }

    //DUT = new Queue6(); 
    public static void TestQueueNum6(Queue DUT) throws Exception
    {

    }

    //DUT = new Queue7(); 
    public static void TestQueueNum7(Queue DUT) throws Exception
    {

    }

    //DUT = new Queue8(); 
    public static void TestQueueNum8(Queue DUT) throws Exception
    {

    }
    public static void main(String[] args)
    {
        //The Queue0 class is a correctly implemented version of the Queue ADT. You may use it in your testing if you are unsure how certain cases should be handled.
        //DO NOT modify the class definition of any of the Queues, it will cause my tests to fail.

        //Test the 8 Queues (Queue1 - Queue8) using this main file. Once you discover a bug, copy all of the Queue operations you called to the respective Test method.
        //My test scripts will verify that the sequence of Queue operations you call will cause a visible bug.
        //The constructor I use to build my Queues for testing is included as a comment before each Test method.
        //All of these Queue can exhibit buggy behavior within 10 methods calls of the Queue class.

        System.out.println("Hello World");
    }
}
