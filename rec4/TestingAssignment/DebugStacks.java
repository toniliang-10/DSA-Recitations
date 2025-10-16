import java.util.function.Supplier;

interface Stack
{
    public void push(int item) throws Exception;
    public int peek() throws Exception;
    public int pop() throws Exception;
    public int size();
}

class Stack0 implements Stack
{
    public final int CAPACITY = 100;
    public int cap = 100;
    private int[] data;
    private int top;

    public Stack0() {
        top = -1;
        data = new int[CAPACITY];
    }
    public Stack0(int size) {
        top = -1;
        data = new int[size];
        cap = size;
    }
    public boolean isEmpty() { return (top == -1); }

    public void push(int item) throws Exception
    {
        if (top == cap-1) throw new Exception("No space left in Stack");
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
    public int size() {return top+1;}
}

/* Wrappers provided in the prompt (left as-is) */
class Stack1 implements Stack
{
    StackAsh local;

    Stack1(int capacity){local = new StackAsh(capacity);}
    public int peek() {return local.peek();}
    public int pop() {return local.pop();}
    public void push(int ele) {local.push(ele);}
    public int size() {return local.size();}
}

class Stack2 implements Stack
{
    StackVig local;

    Stack2(){local = new StackVig();}
    public int peek() {return local.Peek();}
    public int pop() {return local.Pop();}
    public void push(int ele) {local.Push(ele);}
    public int size() {return local.Size();}
}

class Stack3 implements Stack
{
    StackAme local;

    Stack3(){local = new StackAme();}
    public int peek() {return local.peek();}
    public int pop() {return local.pop();}
    public void push(int ele) {local.push(ele);}
    public int size() {return local.size();}
}

class Stack4 implements Stack
{
    StackHar1 local;

    Stack4(){local = new StackHar1();}
    public int peek() {return local.Peek();}
    public int pop() {return local.Pop();}
    public void push(int ele) {local.Push(ele);}
    public int size() {return local.Size();}
}

class Stack5 implements Stack
{
    StackHar2 local;

    Stack5(){local = new StackHar2();}
    public int peek() {return local.Peek();}
    public int pop() {return local.Pop();}
    public void push(int ele) {local.Push(ele);}
    public int size() {return local.Size();}
}

class Stack6 implements Stack
{
    StackHar3 local;

    Stack6(){local = new StackHar3();}
    public int peek() {return local.Peek();}
    public int pop() {return local.Pop();}
    public void push(int ele) {local.Push(ele);}
    public int size() {return local.Size();}
}

class Stack7 implements Stack
{
    StackKas local;

    Stack7(){local = new StackKas();}
    public int peek() {return local.Peek();}
    public int pop() {return local.Pop();}
    public void push(int ele) {local.Push(ele);}
    public int size() {return local.Size();}
}

class Stack8 implements Stack
{
    StackSej local;

    Stack8(int size){local = new StackSej(size);}
    public int peek() {return local.peek();}
    public int pop() {return local.pop();}
    public void push(int ele) {local.push(ele);}
    public int size() {return local.size();}
}

public class DebugStacks {

    /* --------------------- Minimal test harness --------------------- */
    private static void assertEquals(String msg, int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(msg + " | expected=" + expected + " actual=" + actual);
        }
    }
    private static void assertTrue(String msg, boolean cond) {
        if (!cond) throw new AssertionError(msg);
    }
    @FunctionalInterface
    private interface ThrowingIntSupplier { int get() throws Exception; }
    @FunctionalInterface
    private interface ThrowingRunnable { void run() throws Exception; }

    private static void assertThrows(String msg, ThrowingRunnable r) {
        boolean thrown = false;
        try { r.run(); }
        catch (Throwable t) { thrown = true; }
        if (!thrown) throw new AssertionError(msg + " | expected an exception");
    }
    private static int safeCall(String msg, ThrowingIntSupplier s) throws Exception {
        return s.get();
    }

    /* -------------------------- Tests -------------------------- */
    // DUT = new Stack1(4);
    public static void TestStackNum1(Stack DUT) throws Exception
    {
        // Empty behavior
        assertEquals("size() on new stack", 0, DUT.size());
        assertThrows("peek on empty must throw", () -> { DUT.peek(); });
        assertThrows("pop on empty must throw",  () -> { DUT.pop();  });
        assertEquals("size unchanged after empty ops", 0, DUT.size());

        // LIFO & peek non-destructive
        DUT.push(10);
        assertEquals("size after push 10", 1, DUT.size());
        assertEquals("peek should see 10", 10, safeCall("peek", () -> DUT.peek()));
        assertEquals("size unchanged by peek", 1, DUT.size());

        DUT.push(20);
        DUT.push(30); // now 10,20,30 (top=30)
        assertEquals("size after three pushes", 3, DUT.size());
        assertEquals("peek 30", 30, DUT.peek());
        assertEquals("pop 30", 30, DUT.pop());
        assertEquals("peek 20", 20, DUT.peek());
        assertEquals("size after pop", 2, DUT.size());

        // Capacity is 4 for Stack1; pushing 5th should fail
        DUT.push(40); // 10,20,40
        DUT.push(50); // 10,20,40,50 (capacity full)
        assertEquals("size full(4)", 4, DUT.size());
        assertThrows("push beyond capacity must throw", () -> { DUT.push(60); });

        // Drain
        assertEquals("pop 50", 50, DUT.pop());
        assertEquals("pop 40", 40, DUT.pop());
        assertEquals("pop 20", 20, DUT.pop());
        assertEquals("pop 10", 10, DUT.pop());
        assertEquals("size empty", 0, DUT.size());
        assertThrows("pop empty again", () -> { DUT.pop(); });
    }

    // DUT = new Stack2();
    public static void TestStackNum2(Stack DUT) throws Exception
    {
        // Empty behavior first
        assertThrows("pop empty",  () -> { DUT.pop();  });
        assertThrows("peek empty", () -> { DUT.peek(); });

        // Basic LIFO
        DUT.push(1);
        DUT.push(2);
        DUT.push(3);
        assertEquals("size after 3 pushes", 3, DUT.size());
        assertEquals("peek top=3", 3, DUT.peek());
        assertEquals("size unchanged by peek", 3, DUT.size());

        assertEquals("pop 3", 3, DUT.pop());
        assertEquals("peek 2", 2, DUT.peek());
        assertEquals("pop 2", 2, DUT.pop());
        assertEquals("pop 1", 1, DUT.pop());
        assertEquals("size back to 0", 0, DUT.size());

        // After draining, operations should still work
        DUT.push(42);
        assertEquals("peek 42", 42, DUT.peek());
        assertEquals("pop 42", 42, DUT.pop());
        assertEquals("size 0 again", 0, DUT.size());
    }

    // DUT = new Stack3();
    public static void TestStackNum3(Stack DUT) throws Exception
    {
        // Alternating push/pop catches bad top management
        assertThrows("peek empty", () -> { DUT.peek(); });
        DUT.push(5);                // [5]
        DUT.push(6);                // [5,6]
        assertEquals("peek=6", 6, DUT.peek());
        assertEquals("pop=6", 6, DUT.pop());     // [5]
        assertEquals("peek=5", 5, DUT.peek());
        DUT.push(7);                // [5,7]
        assertEquals("size=2", 2, DUT.size());
        assertEquals("pop=7", 7, DUT.pop());     // [5]
        assertEquals("pop=5", 5, DUT.pop());     // []
        assertEquals("size=0", 0, DUT.size());
        assertThrows("pop empty", () -> { DUT.pop(); });

        // Push again to ensure reuse after empty
        DUT.push(9);
        assertEquals("peek=9", 9, DUT.peek());
    }

    // DUT = new Stack4();
    public static void TestStackNum4(Stack DUT) throws Exception
    {
        // Check that peek truly non-destructive across multiple calls
        DUT.push(11);
        DUT.push(22);
        DUT.push(33);
        assertEquals("size=3", 3, DUT.size());
        assertEquals("peek first", 33, DUT.peek());
        assertEquals("peek second same", 33, DUT.peek());
        assertEquals("size unchanged", 3, DUT.size());

        // LIFO pop sequence
        assertEquals("pop 33", 33, DUT.pop());
        assertEquals("pop 22", 22, DUT.pop());
        assertEquals("pop 11", 11, DUT.pop());
        assertEquals("size 0", 0, DUT.size());

        // Underflow must throw
        assertThrows("underflow on pop", () -> { DUT.pop(); });
        assertThrows("underflow on peek", () -> { DUT.peek(); });
    }

    // DUT = new Stack5();
    public static void TestStackNum5(Stack DUT) throws Exception
    {
        // Size accuracy at each step (catches off-by-one)
        assertEquals("start size 0", 0, DUT.size());
        DUT.push(1);  assertEquals("size 1", 1, DUT.size());
        DUT.push(2);  assertEquals("size 2", 2, DUT.size());
        DUT.push(3);  assertEquals("size 3", 3, DUT.size());
        assertEquals("peek=3", 3, DUT.peek());   assertEquals("size still 3", 3, DUT.size());
        assertEquals("pop=3", 3, DUT.pop());     assertEquals("size 2", 2, DUT.size());
        assertEquals("pop=2", 2, DUT.pop());     assertEquals("size 1", 1, DUT.size());
        assertEquals("pop=1", 1, DUT.pop());     assertEquals("size 0", 0, DUT.size());
        assertThrows("peek empty", () -> { DUT.peek(); });
    }

    // DUT = new Stack6();
    public static void TestStackNum6(Stack DUT) throws Exception
    {
        // Mix to catch reused index bugs
        DUT.push(100);
        DUT.push(200);
        assertEquals("peek=200", 200, DUT.peek());
        assertEquals("pop=200", 200, DUT.pop());
        assertEquals("peek=100", 100, DUT.peek());
        DUT.push(300);
        assertEquals("peek=300", 300, DUT.peek());
        assertEquals("size=2", 2, DUT.size());
        assertEquals("pop=300", 300, DUT.pop());
        assertEquals("pop=100", 100, DUT.pop());
        assertEquals("size=0", 0, DUT.size());
        assertThrows("pop empty", () -> { DUT.pop(); });
    }

    // DUT = new Stack7(); (capacity starts at 4 and automatically resizes)
    public static void TestStackNum7(Stack DUT) throws Exception
    {
        // Push beyond initial capacity (4) to verify proper resizing and order
        for (int i = 1; i <= 5; i++) {
            DUT.push(i * 10);  // 10,20,30,40,50
        }
        assertEquals("size after resize to 5", 5, DUT.size());
        assertEquals("peek=50", 50, DUT.peek());

        // Pop all to confirm LIFO across resize boundary
        assertEquals("pop 50", 50, DUT.pop());
        assertEquals("pop 40", 40, DUT.pop());
        assertEquals("pop 30", 30, DUT.pop());
        assertEquals("pop 20", 20, DUT.pop());
        assertEquals("pop 10", 10, DUT.pop());
        assertEquals("size 0", 0, DUT.size());
        assertThrows("peek empty after drain", () -> { DUT.peek(); });
    }

    // DUT = new Stack8(4);
    public static void TestStackNum8(Stack DUT) throws Exception
    {
        // Underflow first
        assertThrows("pop empty", () -> { DUT.pop(); });
        assertThrows("peek empty", () -> { DUT.peek(); });

        // Fill to capacity 4, then check overflow
        DUT.push(7);
        DUT.push(8);
        DUT.push(9);
        DUT.push(10);
        assertEquals("size full=4", 4, DUT.size());
        assertEquals("peek 10", 10, DUT.peek());
        assertThrows("push beyond fixed capacity must throw", () -> { DUT.push(11); });

        // LIFO drain
        assertEquals("pop 10", 10, DUT.pop());
        assertEquals("pop 9", 9, DUT.pop());
        assertEquals("pop 8", 8, DUT.pop());
        assertEquals("pop 7", 7, DUT.pop());
        assertEquals("size 0", 0, DUT.size());
    }

    public static void main(String[] args) throws Exception
    {
        System.out.println("Running DebugStacks tests...\n");

    Object[][] cases = new Object[][]{
        { "Stack1", (Runnable)() -> { try { TestStackNum1(new Stack1(4)); } catch (Exception e) { throw new RuntimeException(e); } } },
        { "Stack2", (Runnable)() -> { try { TestStackNum2(new Stack2());  } catch (Exception e) { throw new RuntimeException(e); } } },
        { "Stack3", (Runnable)() -> { try { TestStackNum3(new Stack3());  } catch (Exception e) { throw new RuntimeException(e); } } },
        { "Stack4", (Runnable)() -> { try { TestStackNum4(new Stack4());  } catch (Exception e) { throw new RuntimeException(e); } } },
        { "Stack5", (Runnable)() -> { try { TestStackNum5(new Stack5());  } catch (Exception e) { throw new RuntimeException(e); } } },
        { "Stack6", (Runnable)() -> { try { TestStackNum6(new Stack6());  } catch (Exception e) { throw new RuntimeException(e); } } },
        { "Stack7", (Runnable)() -> { try { TestStackNum7(new Stack7());  } catch (Exception e) { throw new RuntimeException(e); } } }, // auto-resize
        { "Stack8", (Runnable)() -> { try { TestStackNum8(new Stack8(4)); } catch (Exception e) { throw new RuntimeException(e); } } }
    };

    int passed = 0;
    for (Object[] c : cases) {
        String name = (String)c[0];
        Runnable run  = (Runnable)c[1];
        try {
            run.run();
            System.out.println("✓ " + name + " tests passed");
            passed++;
        } catch (AssertionError ae) {
            System.out.println("✗ " + name + " tests FAILED (assertion): " + ae.getMessage());
        } catch (Throwable t) {
            System.out.println("✗ " + name + " tests FAILED (exception): " + t.getClass().getSimpleName() + " - " + t.getMessage());
        }
    }

    System.out.println("\nSummary: " + passed + "/" + cases.length + " stacks passed all tests.");
    }
}