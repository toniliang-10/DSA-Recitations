// Java Program implement 
// Red-Black Tree

enum Color {
    RED, BLACK
}

// Node Class
class Node<T extends Comparable<T>> {
    T data;
    Node<T> left;
    Node<T> right;
    Node<T> parent;
    Color color;

    // Constructor to create a new node
    Node(T data) {
        this.data = data;
      
          // New nodes are always red when inserted
        this.color = Color.RED; 
        this.left = null;
        this.right = null;
        this.parent = null;
    }
}

public class RedBlackTree<T extends Comparable<T>> {
    private Node<T> root;
    private final Node<T> TNULL; // Sentinel node for null references

    // Constructor to initialize the Red-Black Tree
    public RedBlackTree() {
        TNULL = new Node<>(null);
        TNULL.color = Color.BLACK;
        root = TNULL;
    }

    // Inorder traversal helper function
    private void inOrderHelper(Node<T> node) {
        if (node != TNULL) {
            inOrderHelper(node.left);
            System.out.print(node.data + " ");
            inOrderHelper(node.right);
        }
    }

    // Function to start inorder traversal
    public void inorder() {
        inOrderHelper(this.root);
    }

    // Getter method for root (needed for testing)
    public Node<T> getRoot() {
        return this.root;
    }

    // Function to perform left rotation
    public void leftRotate(Node<T> x) {

    }

    // Function to perform right rotation
    public void rightRotate(Node<T> x) {

    }

    // Function to insert a new node
    public void insert(T key) {
        Node<T> node = new Node<>(key);
        node.parent = null;
        node.left = TNULL;
        node.right = TNULL;
        node.color = Color.RED; // New node must be red

        Node<T> y = null;
        Node<T> x = this.root;

        // Find the correct position to insert the new node
        while (x != TNULL) {
            y = x;
            /*You write this part (assign x)*/
        }

        node.parent = y;
        /*You write this part (insert x) */

        // Fix the tree if the properties are violated
        if (node.parent == null) {
            node.color = Color.BLACK;
            return;
        }
        if (node.parent.parent == null) return;

        fixInsert(node);
    }

    // Function to fix violations after insertion
    private void fixInsert(Node<T> k) {
        Node<T> u;
        while (k.parent.color == Color.RED) {
            if (k.parent == k.parent.parent.right) {
                u = k.parent.parent.left;
                if (u.color == Color.RED) {
                    /*You write this part, red Uncle, red parent */
                } else {
                    if (k == k.parent.left) {
                        /*You write this part, left child of a right child */
                    }
                    /*You write this part, right child of a right child */
                }
            } else {
                u = k.parent.parent.right;

                if (u.color == Color.RED) {
                    /*You write this part, red Uncle, red parent */
                } else {
                    if (k == k.parent.right) {
                        /*You write this part, right child of a left child */
                    }
                    /*You write this part, left child of a left child */
                }
            }
            if (k == root) {
                break;
            }
        }
        root.color = Color.BLACK;
    }

    // Function to search for a node with given key
    //Reminder of how to do object compares:
    //  key1.compareTo(key2)
    public Node<T> search(T key) {
        return null;
    }

    // Function to find the maximum node in a subtree
    private Node<T> maximum(Node<T> node) {
        /*You write this part, return the maximum value of the subtree rooted at node */
        return null;
    }

    // Function to delete a node with given key
    public void delete(T key) {
        Node<T> node = search(key);
        if (node == TNULL) {
            return; // Key not found
        }
        deleteNode(node);
    }

    // Function to delete a node
    private void deleteNode(Node<T> node) {
        Node<T> y = node;
        Node<T> x;
        Color yOriginalColor = y.color;
        if (node.left == TNULL) {
            x = node.right;
            rbTransplant(node, node.right);
        } else if (node.right == TNULL) {
            x = node.left;
            rbTransplant(node, node.left);
        } else {
            y = maximum(node.left);
            yOriginalColor = y.color;
            x = y.left;
            if (y.parent == node) {
                x.parent = y;
            } else {
                /*You write this part
                 * fix the subtree at y (y will get promoted to node but you need to handle its children)
                 * You should also fix y's pointers so that it is ready to replace node
                 * HINT: I did it with 1 call to rbTransplant and 2 pointer assignments
                 *      The pointer assignments are on different nodes, one child, and one parent pointer
                 */
            }
            rbTransplant(node, y);
            y.right = node.right;
            y.right.parent = y;
            y.color = node.color;
        }
        if (yOriginalColor == Color.BLACK) {
            fixDelete(x);
        }
    }

    // Function to transplant nodes
    //remove u, replace with v
    private void rbTransplant(Node<T> u, Node<T> v) {
        if (u.parent == null) {
            root = v;
        } else if (u == u.parent.left) {
            u.parent.left = v;
        } else {
            u.parent.right = v;
        }
        v.parent = u.parent;
    }

    // Function to fix violations after deletion
    private void fixDelete(Node<T> x) {
        Node<T> s;
        while (x != root && x.color == Color.BLACK) {
            if (x == x.parent.left) {
                s = x.parent.right;
                if (s.color == Color.RED) {
                    s.color = Color.BLACK;
                    x.parent.color = Color.RED;
                    leftRotate(x.parent);
                    s = x.parent.right;
                }
                if (s.left.color == Color.BLACK && s.right.color == Color.BLACK) {
                    s.color = Color.RED;
                    x = x.parent;
                } else {
                    if (s.right.color == Color.BLACK) {
                        s.left.color = Color.BLACK;
                        s.color = Color.RED;
                        rightRotate(s);
                        s = x.parent.right;
                    }
                    s.color = x.parent.color;
                    x.parent.color = Color.BLACK;
                    s.right.color = Color.BLACK;
                    leftRotate(x.parent);
                    x = root;
                }
            } else {
                /*You write this part
                 * HINT: Use the same structure as the if statement
                 *   draw a diagram to see how colors and directions change.
                 */
            }
        }
        x.color = Color.BLACK;
    }

    // Function to check if a tree is a valid Red-Black Tree
    public boolean isRedBlackTree() {
        return false;
    }

    // Main function to test the Red-Black Tree implementation
    public static void main(String[] args) {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        tree.insert(55);
        tree.insert(40);
        tree.insert(65);
        tree.insert(60);
        tree.insert(75);
        tree.insert(57);


        System.out.println("\nInorder traversal:");
        tree.inorder();


        // Test search functionality
        System.out.println("\n\nTesting search:");
        Node<Integer> found = tree.search(60);
        if (found != null && found.data != null) {
            System.out.println("Found: " + found.data);
        } else {
            System.out.println("Not found: 60");
        }

        Node<Integer> notFound = tree.search(100);
        if (notFound != null && notFound.data != null) {
            System.out.println("Found: " + notFound.data);
        } else {
            System.out.println("Not found: 100");
        }

        // Test isRedBlackTree
        System.out.println("\nIs valid Red-Black Tree: " + tree.isRedBlackTree());

        // Test delete
        System.out.println("\nDeleting 60:");
        tree.delete(60);
        System.out.println("Inorder after deletion:");
        tree.inorder();
        System.out.println("\nIs still valid Red-Black Tree: " + tree.isRedBlackTree());
    }
}