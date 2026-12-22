import java.util.ArrayList;

public class BST {

    Node root;

    /**
     * Precondition: None.
     * Postcondition: Initializes an empty BST with root set to null.
     */
    public BST() {
        root = null;
    }

    // Add the following functions to your BST
    // Please use this code to verify your tree integrity
    public boolean isBSTOrNot() {
        return isBSTOrNot(this.root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean isBSTOrNot(Node root, int minValue, int maxValue) {
        // check for root is not null or not
        if (root == null) {
            return true;
        }
        // check for current node value with left node value and right node value and
        // recursively check for left sub tree and right sub tree
        if (root.key >= minValue && root.key <= maxValue && isBSTOrNot(root.left, minValue, root.key)
                && isBSTOrNot(root.right, root.key, maxValue)) {
            return true;
        }
        return false;
    }

    // please use the following pieces of code to display your tree in a more easy
    // to follow style (Note* you'll need to place the Trunk class in it's own file)
    public static void showTrunks(Trunk p) {
        if (p == null) {
            return;
        }

        showTrunks(p.prev);
        System.out.print(p.str);
    }

    public void printTree() {
        printTree(root, null, false);
    }

    private void printTree(Node root, Trunk prev, boolean isLeft) {
        if (root == null) {
            return;
        }

        String prev_str = "    ";
        Trunk trunk = new Trunk(prev, prev_str);

        printTree(root.right, trunk, true);

        if (prev == null) {
            trunk.str = "———";
        } else if (isLeft) {
            trunk.str = ".———";
            prev_str = "   |";
        } else {
            trunk.str = "`———";
            prev.str = prev_str;
        }

        showTrunks(trunk);
        System.out.println(" " + root.key);

        if (prev != null) {
            prev.str = prev_str;
        }
        trunk.str = "   |";

        printTree(root.left, trunk, false);
    }

    // Create a class called BST.java with the following starter code:

    // Precondition: key is a valid integer.
    // Postcondition: Inserts key into the BST
    void insert(int key) {
        if(root == null){
            root = new Node(key);
        }
        else{
         insertHelper(null ,root, key);
        }
    }

    // Precondition: current is null or the root of a valid BST subtree; key is an
    // integer.
    // Postcondition: Recursively finds the proper null spot for key, creates a new
    // Node,
    // and returns the updated subtree root.

    private Node insertHelper(Node prev, Node current, int key) {
        // empty spot where the new node belongs
        if (current == null) {
            return new Node(key);
        }
        // go left if smaller, right if larger
        if (key < current.key) {
            System.out.println("inserting on the left");
            current.left = insertHelper(current, current.left, key);
            
        } else if (key > current.key) {
            System.out.println("inserting on the right");
            current.right = insertHelper(current, current.right, key);
  
        }
        System.out.println("done inserting so recurring back up node: "+current.key);
        //TODO: something around here
        updateBalance(current, prev);
        return current;
    }

    // Precondition: key is a integer.
    // Postcondition: Returns true if key exists in the BST, false otherwise.

    boolean search(int key) {
        return searchHelper(root, key);
    }

    // Precondition: current is null or the root of a subtree
    // Postcondition: returns true if key is found in the subtree rooted at current,
    // false otherwise.

    private boolean searchHelper(Node current, int key) {
        if (current == null) {
            return false;
        }
        if (key == current.key) {
            return true;
        }
        if (key < current.key) {
            return searchHelper(current.left, key);
        }
        return searchHelper(current.right, key);
    }

    public void remove(int key) {
        root = removeHelper(root, key);
    }

    // Precondition: current is null or the root of BST and key is an integer.
    // Postcondition: removes the node containing key

    private Node removeHelper(Node current, int key) {
        if (current == null) {
            return null;
        }

        if (key < current.key) {
            current.left = removeHelper(current.left, key);
        } else if (key > current.key) {
            current.right = removeHelper(current.right, key);
        } else {
            // Leaf node
            if (current.left == null && current.right == null) {
                return null;
            }
            // One child
            if (current.left == null) {
                return current.right;
            }
            if (current.right == null) {
                return current.left;
            }
            // Two child
            Node successor = current.right;
            while (successor.left != null) {
                successor = successor.left;
            }
            current.key = successor.key;
            current.right = removeHelper(current.right, successor.key);
        }
        return current;
    }

    // Pre con: none
    // post con: string of BST is returned
    public String toString() {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        toStringHelper(root, 0, result);
        String jian = "";

        for (int i = 0; i < result.size(); i++) {
            for (int j = 0; j < result.get(i).size(); j++) {
                jian += result.get(i).get(j) + " ";
            }
            jian += "\n";
        }

        return jian;
    }

    // pre con: valid tree
    // post con:output is returned with the nodes of each level separated
    private void toStringHelper(Node node, int level, ArrayList<ArrayList<Integer>> output) {
        if (node == null) {
            return;
        }

        if (level >= output.size()) {
            output.add(new ArrayList<>());
        }
        output.get(level).add(node.key);
        toStringHelper(node.left, level + 1, output);
        toStringHelper(node.right, level + 1, output);

    }
    // rotates the tree such that the subRoot is replaced with it's right child with
    // subRoot becoming the left child of the new subRoot. prev now points to the
    // new subRoot.

    private void rotateLeft(Node subRoot, Node prev) {
        Node newRoot = subRoot.right;
        subRoot.right = newRoot.left;
        newRoot.left = subRoot;

        System.out.println("new root is "+newRoot.key);
        if (prev == null) {
            System.out.println("reassigned root to "+newRoot.key);
            root = newRoot;
        }
        else if (prev.right == subRoot) {
            prev.right = newRoot;
        }
        else {
            prev.left = newRoot;
        }
      //  printTree();
    }

    // rotates the tree such that the subRoot is replaced with it's left child with
    // subRoot becoming the right child of the new subRoot. prev now points to the
    // new subRoot.

    private void rotateRight(Node subRoot, Node prev) {
        Node newRoot = subRoot.left;
        subRoot.left = newRoot.right;
        newRoot.left = subRoot;

 
        if (prev == null) {
            root = newRoot;
        }
        if (prev.right == subRoot) {
            prev.right = newRoot;
        }
        if (prev.left == subRoot) {
            prev.left = newRoot;
        }
    }

    // returns the height of the node

    /*
     * Please note*** We defined height as
     * "the number of vertices below the input node in the longest path to a leaf"
     * which is the more mathematical definition. However for figuring out the
     * balance of our tree it will be a lot easier to define height as
     * "the number of nodes (including the input node) in the longest path from the node to a leaf"
     * . I recommend coding this using the latter definition.
     */

    // pre con: none
    // post con: returns the height of the longest path from the given node
    private int height(Node node) {
        int countLeft = 0;
        int countRight = 0;

        if (node == null) {
            return 0;
        }
        if (node.right == null && node.left == null) {
            return 1;
        }

        if (node.left != null) {
            countLeft = height(node.left) + 1;
        }

        if (node.right != null) {
            countRight = height(node.right) + 1;
        }

        if (countRight > countLeft) {
            return countRight;
        } else {
            return countLeft;
        }
    }

    // returns the balance at the specified node

    // pre condition: none
    // Post Con: returns the balance of the node
    private int balance(Node node) {
        return height(node.right) - height(node.left);
    }

    private void updateBalance(Node curr, Node prev){
        //do nothing
        if(balance(curr)>=2){
            rotateLeft(curr,prev);
        }
        else if(balance(curr)<=-2){
            rotateRight(curr,prev);
        }
        printTree();
    }

    public static void main(String[] args) {
        BST whatever = new BST();
        // whatever.insert(20);
        // whatever.insert(40);
        // whatever.insert(50);
        whatever.insert(30);
        whatever.insert(20);
        whatever.insert(10);
        // whatever.insert(10);
        // whatever.insert(12);
        whatever.printTree();
        // System.out.println(whatever.height(whatever.root));
        // System.out.println(whatever.balance(whatever.root));
        // whatever.remove(12);
        // whatever.printTree();
        // whatever.remove(20);
        // whatever.printTree();
        // whatever.remove(50);
        // whatever.printTree();
        // whatever.toString();
    }
}
