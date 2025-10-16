public class Location implements Cloneable
{
	private double x;
	private double y;
	
	public Location(double xInit, double yInit)
	{
		x = xInit;
		y = yInit;
	}
	
	public double getX() { return x;}
	public double getY() { return y;}
	public void setX(double newX) { x = newX;}
	public void setY(double newY) { y = newY;}
	
	public Location clone() throws RuntimeException
	{
		Location answer;
		try { answer = (Location)super.clone();}
		catch (CloneNotSupportedException e){ throw new RuntimeException("Clone not supported");}
		return answer;
	}
	
	public static double distance(Location p1, Location p2) 
	{
		double a, b, c_squared;
		if ((p1==null)||(p2==null))
			return Double.NaN;
		a = p1.x - p2.x;
		b = p1.y - p2.y;
		c_squared = a*a + b*b;
		return Math.sqrt(c_squared);
	}
	
	public boolean equals(Object obj)
	{
		if (obj instanceof Location)
		{
			Location candidate = (Location) obj;
			return (candidate.x == x) && (candidate.y == y);
		}
		else
		return false;
	}
	
	/*
	HW Q2: Implement the following 3 methods of the Location class.
	*/
	
	public static Location midpoint(Location p1, Location p2) 
	{
		return null;
	}
	
	public void rotate90() 
	{

	}
	public void shift(double xAmount, double yAmount) 
	{

	}
	
	/*
	HW Q3:
	You must test all 9 methods (listed below) in the Bag class on the Bag object passed into the method:
	
	public int getCapacity()
	public int size()
	public void ensureCapacity(int minimumCapacity)	
	public void add(int element) 	
	public void addAll(Bag addend)	
	public static Bag union(Bag b1, Bag b2)
	public int countOccurrences(int target)
	public boolean remove(int target)
	public void trimToSize() 
	
	
	If you need to construct additional Bag objects here are the two constructors:
	public Bag()
	public Bag(int initialCapacity)
	*/
	
	public static void testBag(Bag DUT)
	{
		System.out.println("=== Testing Bag Class Methods ===");
		
		// Test 1: getCapacity()
		System.out.println("1. Testing getCapacity():");
		int initialCapacity = DUT.getCapacity();
		System.out.println("   Initial capacity: " + initialCapacity);
		
		// Test 2: size()
		System.out.println("2. Testing size():");
		int initialSize = DUT.size();
		System.out.println("   Initial size: " + initialSize);
		
		// Test 3: ensureCapacity(int minimumCapacity)
		System.out.println("3. Testing ensureCapacity():");
		DUT.ensureCapacity(20);
		int newCapacity = DUT.getCapacity();
		System.out.println("   Capacity after ensureCapacity(20): " + newCapacity);
		
		// Test 4: add(int element)
		System.out.println("4. Testing add():");
		DUT.add(5);
		DUT.add(10);
		DUT.add(5); // Add duplicate to test countOccurrences later
		DUT.add(15);
		int sizeAfterAdd = DUT.size();
		System.out.println("   Size after adding 4 elements: " + sizeAfterAdd);
		
		// Test 5: addAll(Bag addend)
		System.out.println("5. Testing addAll():");
		Bag otherBag = new Bag();
		otherBag.add(20);
		otherBag.add(25);
		otherBag.add(30);
		int sizeBeforeAddAll = DUT.size();
		DUT.addAll(otherBag);
		int sizeAfterAddAll = DUT.size();
		System.out.println("   Size before addAll: " + sizeBeforeAddAll);
		System.out.println("   Size after addAll: " + sizeAfterAddAll);
		
		// Test 6: static union(Bag b1, Bag b2)
		System.out.println("6. Testing static union():");
		Bag bag1 = new Bag();
		bag1.add(100);
		bag1.add(200);
		Bag bag2 = new Bag();
		bag2.add(300);
		bag2.add(400);
		Bag unionResult = Bag.union(bag1, bag2);
		System.out.println("   Union result size: " + unionResult.size());
		
		// Test 7: countOccurrences(int target)
		System.out.println("7. Testing countOccurrences():");
		int count5 = DUT.countOccurrences(5);
		int count10 = DUT.countOccurrences(10);
		int count999 = DUT.countOccurrences(999); // Non-existent element
		System.out.println("   Count of 5: " + count5);
		System.out.println("   Count of 10: " + count10);
		System.out.println("   Count of 999 (non-existent): " + count999);
		
		// Test 8: remove(int target)
		System.out.println("8. Testing remove():");
		int sizeBeforeRemove = DUT.size();
		boolean removed5 = DUT.remove(5);
		boolean removed999 = DUT.remove(999); // Non-existent element
		int sizeAfterRemove = DUT.size();
		System.out.println("   Size before remove: " + sizeBeforeRemove);
		System.out.println("   Removed 5: " + removed5);
		System.out.println("   Removed 999 (non-existent): " + removed999);
		System.out.println("   Size after remove: " + sizeAfterRemove);
		
		// Test 9: trimToSize()
		System.out.println("9. Testing trimToSize():");
		int capacityBeforeTrim = DUT.getCapacity();
		DUT.trimToSize();
		int capacityAfterTrim = DUT.getCapacity();
		System.out.println("   Capacity before trimToSize: " + capacityBeforeTrim);
		System.out.println("   Capacity after trimToSize: " + capacityAfterTrim);
		
		System.out.println("=== Bag Testing Complete ===");
	}
	
	public String toString(){ return "(x=" + x + " y=" + y + ")";}
	
	public static void main(String args[])
	{
		Location data = new Location(2.4, 3.5);
		Location data2 = new Location(6.4, 1.5);
		//Location data3 = midpoint(data, data2);
		//System.out.println(data3.toString());
		//System.out.println(data.toString());
		System.out.println("The distance between these is: "+distance(data, data2));
		//data2.rotate90();
		System.out.println(data2.toString());
		
		// Test the Bag class
		System.out.println("\n");
		Bag testBag = new Bag();
		testBag(testBag);
	}
	
	
}