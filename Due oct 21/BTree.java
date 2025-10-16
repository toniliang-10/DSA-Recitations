// Java Program for Implementaion B-Tree

class BTreeNode {
	boolean accessed;
    int[] data; // Array to store data 
    int t; // Minimum degree (defines the range for number of data)
	//Maximum degree is 2t + 1
    BTreeNode[] children; // Array to store child pointers
    int n; // Current number of data
    boolean leaf; // True when node is leaf, else False

    public BTreeNode(int t, boolean leaf) {
        this.t = t;
        this.leaf = leaf;

        data = new int[2 * t + 1];
        children = new BTreeNode[2 * t + 2];
        n = 0;
		accessed = false;
    }
	
	//Helper function to count accessed nodes from insert/search
	public boolean wasAccessed()
	{
		boolean ret_val = accessed;
		accessed = false;
		return ret_val;
	}

    // Function to search given key in subtree
    // rooted with this node
    public BTreeNode search(int key) {
		//HW question 2b
		accessed = true; // Mark this node as accessed
		
		// Find the first key greater than or equal to the search key
		int i = 0;
		while (i < n && key > data[i]) {
			i++;
		}
		
		// If the key is found in this node
		if (i < n && key == data[i]) {
			return this;
		}
		
		// If this is a leaf node, the key is not in the tree
		if (leaf) {
			return null;
		}
		
		// Recursively search in the appropriate child
		return children[i].search(key);
    }
	
	// Function to check if the current node is the root of a valid BTree
	//Sorted, Bounded by parents, valid size
    public boolean isBTree() {
		//HW question 2a
		
		// Check if data is sorted
		for (int i = 1; i < n; i++) {
			if (data[i] <= data[i - 1]) {
				return false;
			}
		}
		
		// Check children if not leaf
		if (!leaf) {
			// Must have n+1 children
			if (children[0] == null) {
				return false;
			}
			
			// Check first child - all keys must be less than data[0]
			if (!children[0].isBTree(Integer.MIN_VALUE, data[0])) {
				return false;
			}
			
			// Check middle children - keys must be between data[i-1] and data[i]
			for (int i = 1; i < n; i++) {
				if (children[i] == null) {
					return false;
				}
				if (!children[i].isBTree(data[i - 1], data[i])) {
					return false;
				}
			}
			
			// Check last child - all keys must be greater than data[n-1]
			if (children[n] == null) {
				return false;
			}
			if (!children[n].isBTree(data[n - 1], Integer.MAX_VALUE)) {
				return false;
			}
		}
		
		return true;
    }
	
	//Optional Helper Function (from Prof. Benz's solution)
	public boolean isBTree(int min, int max) {
        boolean validKids = true;
		
		// Check node size constraints (except for root)
		// Internal and leaf nodes should have between t-1 and 2t keys
		// Note: This check should not apply to root, so we pass min/max bounds
		// to distinguish root from other nodes
		
		// Check data bounds - all keys must be within [min, max]
		for (int i = 0; i < n; i++) {
			if (data[i] <= min || data[i] >= max) {
				return false;
			}
		}
		
		// Check if data is sorted
		for (int i = 1; i < n; i++) {
			if (data[i] <= data[i - 1]) {
				return false;
			}
		}
		
		// Check children if not leaf
		if (!leaf) {
			// Must have n+1 children
			if (children[0] == null) {
				return false;
			}
			
			// Check first child with bound [min, data[0]]
			validKids = validKids && children[0].isBTree(min, data[0]);
			
			// Check middle children with bounds [data[i-1], data[i]]
			for (int i = 1; i < n; i++) {
				if (children[i] == null) {
					return false;
				}
				validKids = validKids && children[i].isBTree(data[i - 1], data[i]);
			}
			
			// Check last child with bound [data[n-1], max]
			if (children[n] == null) {
				return false;
			}
			validKids = validKids && children[n].isBTree(data[n - 1], max);
		}

        return validKids;
    }

    // Function to insert a new key
    // in subtree rooted with this node
    public void insertNonFull(int key) {
		//HW question 1 & 3
		accessed = true; // Mark this node as accessed
        int i = n - 1; //start from the back of the current node
        if (leaf) { //Assume we only get here if there is gaurenteed to be space
		
			//Shift the data in the current node to insert the key
			while (i >= 0 && key < data[i]) {
				data[i + 1] = data[i];
				i--;
			}

			//insert key, increase node size variable
			data[i + 1] = key;
			n++;
        }
		else {
			//traverse the node until you find the right index
			while (i >= 0 && key < data[i]) {
				i--;
			}
			i++; // Move to the correct child index

			//If the child you want to insert the node into is full, split it
            if (children[i].n == 2 * t + 1) {
                splitChild(i, children[i]);
				//decide which of the split children should get the new data
                if (key > data[i])
                    i++;
            }
			//insert into the child
            children[i].insertNonFull(key);
        }
    }

    // Function to split the child node
	//Provided for you
    public void splitChild(int i, BTreeNode y) {
        BTreeNode z = new BTreeNode(y.t, y.leaf);
        z.n = t; // Right node gets t keys

        // Copy t keys to the right node (positions t+1 to 2t)
        for (int j = 0; j < t; j++)
            z.data[j] = y.data[j + t + 1];

        if (!y.leaf) {
            // Copy t+1 children to the right node (positions t+1 to 2t+1)
            for (int j = 0; j <= t; j++)
                z.children[j] = y.children[j + t + 1];
        }

        y.n = t; // Left node gets t keys
        
        // Clear the references to the moved children in the original node
        if (!y.leaf) {
            for (int j = t + 1; j <= 2 * t + 1; j++)
                y.children[j] = null;
        }

        for (int j = n; j >= i + 1; j--)
            children[j + 1] = children[j];

        children[i + 1] = z;

        for (int j = n - 1; j >= i; j--)
            data[j + 1] = data[j];

        data[i] = y.data[t]; // Move the middle key up (position t)
        n++;
    }

    // Function to print all data in the
    // subtree rooted with this node
	// parentesis to help identify when BTreeNodes end
    public void printInOrder() {
        int i;

        for (i = 0; i < n; i++) {
            if (!leaf)
			{
				System.out.print("(");
                children[i].printInOrder();
				System.out.print(")");
			}
            System.out.print(data[i] + " ");
        }

        if (!leaf)
		{
			System.out.print("(");
            children[i].printInOrder();
			System.out.print(")");
		}
    }
	
	// Function to print all data in the
    // subtree rooted with this node
    public int getAccessInOrder() {
		//HW question 3 (You must modify this and insert/search)
        int i;
		int count = 0;
		if(wasAccessed()) count++;

		//count all the subtree accessed nodes
		if (!leaf) {
			for (i = 0; i <= n; i++) {
				if (children[i] != null) {
					count += children[i].getAccessInOrder();
				}
			}
		}
		return count;
    }
}

public class BTree {
    // Pointer to root node
    private BTreeNode root;

    // Minimum degree
    private int t;

    public BTree(int t) {
        this.t = t;
        root = null;
    }

    // Function to search a key in this tree
    public BTreeNode search(int key) {
		BTreeNode ret_value = (root == null) ? null : root.search(key);
		this.printBTreeAccess();
		return ret_value;
    }

    // Function to insert a key into the B-tree
    public void insert(int key) {
        if (root == null) {
            root = new BTreeNode(t, true);
            root.data[0] = key;
            root.n = 1;
        } else {
            if (root.n == 2 * t + 1) {
                BTreeNode newRoot = new BTreeNode(t, false);
                newRoot.children[0] = root;
                newRoot.splitChild(0, root);

                int i = 0;

                if (newRoot.data[0] < key)
                    i++;

                newRoot.children[i].insertNonFull(key);
                root = newRoot;
            } else {
                root.insertNonFull(key);
            }
        }
		printBTreeAccess();
    }

    // Function to print the entire B-tree
    public void printBTree() {
        if (root != null)
		{
			System.out.print("(");
            root.printInOrder();
			System.out.print(")");
		}

        System.out.println();
    }
	
    // Function to print the access count of the B-tree
    public void printBTreeAccess() {
        int count = 0;
		if (root != null)
            count += root.getAccessInOrder();

        System.out.println("Total Nodes Accessed: "+ count);
    }
    
    // Function to check if the B-tree is valid
    public boolean isBTree() {
        if (root == null) {
            return true; // Empty tree is valid
        }
        return root.isBTree();
    }

    public static void main(String[] args) {
        // Create a B-tree with minimum degree 2
        BTree bTree = new BTree(2);
            
        bTree.insert(10);
        bTree.insert(5);
        bTree.insert(20);
        bTree.insert(15);
        bTree.insert(25);
        bTree.insert(12);
        bTree.insert(8);

		System.out.print("B-tree : ");
        bTree.printBTree();
		
        bTree.insert(6);
        bTree.insert(12);
        bTree.insert(30);

        System.out.print("B-tree : ");
        bTree.printBTree();

        int searchKey = 6;
        BTreeNode foundNode = bTree.search(searchKey);

        if (foundNode != null)
            System.out.println("Key " + searchKey + " found in the B-tree.");
        else
            System.out.println("Key " + searchKey + " not found in the B-tree.");
    }
}