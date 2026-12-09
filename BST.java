class Node{
    int key;
    Node left, right;

    public Node(int item)
    {
        key = item;
        left = right = null;
    }

}

//Create a class called BST.java with the following starter code:



public class BST {
    Node root;

    /**
     * Precondition: None.
     * Postcondition: Initializes an empty BST with root set to null.
     */
    public BST() {
        root = null;
    }

     //Precondition: key is a valid integer.
     //Postcondition: Inserts key into the BST
    void insert(int key) {
        root = insertHelper(root, key);
    }


     //Precondition: current is null or the root of a valid BST subtree; key is an integer.
     //Postcondition: Recursively finds the proper null spot for key, creates a new Node,
     //and returns the updated subtree root.

    private Node insertHelper(Node current, int key) {
        //empty spot where the new node belongs
        if (current == null) {
            return new Node(key);
        }

        //go left if smaller, right if larger
        if (key < current.key) {
            current.left = insertHelper(current.left, key);
        } else if (key > current.key) {
            current.right = insertHelper(current.right, key);
        }

        return current;
    }
}

     //Precondition: key is a integer.
      //Postcondition: Returns true if key exists in the BST, false otherwise.

    boolean search(int key) {
        return searchHelper(root, key);
    }

     //Precondition: current is null or the root of a subtree
     //Postcondition: returns true if key is found in the subtree rooted at current, false otherwise.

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

     //Precondition: current is null or the root of BST and key is an integer.
     //Postcondition: removes the node containing key

    private Node removeHelper(Node current, int key) {
        if (current == null) {
            return null;
        }

        if (key < current.key) {
            current.left = removeHelper(current.left, key);
        } else if (key > current.key) {
            current.right = removeHelper(current.right, key);
        } else {
            //Leaf node
            if (current.left == null && current.right == null) {
                return null;
            }
            //One child
            if (current.left == null) {
                return current.right;
            }
            if (current.right == null) {
                return current.left;
            }
            //Two child
            Node successor = current.right;
            while (successor.left != null) {
                successor = successor.left;
            }
            current.key = successor.key;
            current.right = removeHelper(current.right, successor.key);
        }
        return current;
    }



    public String toString(){

    }




