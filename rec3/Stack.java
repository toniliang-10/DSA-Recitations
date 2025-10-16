public class Stack implements Cloneable {
	
	public final int CAPACITY = 100;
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
	


	//ignore all input that isn’t: ‘(‘, ‘)', ‘{‘, ‘}‘, ‘[‘, or ‘]‘
	public static boolean validParens(String input)
	{
		if (input == null) return false;
		Stack stack = new Stack();
		
		for (char e: input.toCharArray()){
			if (e == '(' || e == '{' || e == '['){
				try {
					stack.push(e);
				} catch (Exception ex) {
					return false;
				}
			} else if (e == ')' || e == '}' || e == ']'){
				if (stack.isEmpty()) return false;
				char top;
				try {
					top = (char) stack.pop();
				} catch (Exception ex) {
					return false;
				}
				if (e == ')' && top != '(') return false;
				if (e == '}' && top != '{') return false;
				if (e == ']' && top != '[') return false;
			}
		}
		
		return stack.isEmpty();
	}
	//ignore all input that isn’t: ‘+‘, ‘-', ‘*‘, ‘/‘, or 0-9
	//*Use integer division)
	public static int evaluatePostfix(String input) throws Exception
	{
		if (input == null) return 0;
		Stack stack = new Stack();
		for (char e: input.toCharArray()){
			if (e == '+' || e == '-' || e == '*' || e == '/'){
				int nums2 = stack.pop();
				int nums1 = stack.pop();
				int result = 0;
				if (e == '+') result = nums1 + nums2;
				if (e == '-') result = nums1 - nums2;
				if (e == '*') result = nums1 * nums2;
				if (e == '/') result = nums1 / nums2;
				stack.push(result);
			} else if (e >= '0' && e <= '9'){
				stack.push(e - '0');
			}
		}
		return stack.pop();
	}

	

	public static void main(String args[]) throws Exception
	{
		System.out.println("Hello World");
	}

	// Stack methods (clone not shown)
}
