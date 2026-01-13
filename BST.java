package project5;
import java.util.Iterator;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;

/**
    * A modified Binary Search Tree (BST) that stores elements in proper order.
    * Its purpose is to serve as a reference for making the maze class.
    * Unlike the normal BST there are many additional methods to make the task easier.
    * @author Akiva Okumoto Forrester
**/

public class BST<E extends Comparable<E>> extends Object implements Iterable<E> {

    private BSTNode root;
    private int size;
    private int height;
    //For the add class check if the data has already been added or not
    private boolean added;
    private boolean found;

    /**
     * The ordinary constructor for BST
     * Sets the default root, size, and height for everything
    **/
    
    public BST() {
        this.root = null;
        this.size = 0;
        height = 0;
    }

    /**
     * The constructor for BST which takes in a collection
     * Creates the binary search tree based on the items from the collection
    **/

    public BST(E[] collection) {
        this.root = null;
        this.size = 0;
        height = 0;

        if (collection == null) {
            return;
        }

        //Iterate through each item in the collection
        for (E item : collection) {
            if (item != null) {
                add(item);
            }
        }
    }

    /*
     * Node class for this BST
     * Unlike the usual BST the comparator is always set to default
    */
    protected class BSTNode implements Comparable <BSTNode> {
        E data;
        BSTNode left;
        BSTNode right;

        public BSTNode (E data) {
            this.data = data;
        }

        public BSTNode (E data, BSTNode left, BSTNode right) {
            this.data = data;
            this.left = left;
            this.right = right;
        }

        public int compareTo(BSTNode other) {
            return this.data.compareTo(other.data);
        }
    }

    /**
     * Adds the specified element to this tree if it is not present.
     * If this tree already contains the element, the call leaves the
     * tree unchanged and returns false.
     * @param data element to be added to this tree
     * @return true if this tree did not already contain the specified element
     * @throws NullPointerException if the specified element is null
     */
    public boolean add (E data) {
        added = false;
        if (data == null) {
            throw new NullPointerException("Data doesn't exist");
        }
        root = add(data, root);

        if (added) {
            size++;
            height = heightCalculator(root);
        }

        return added;
    }

    /**
     * The recursive implementation of add.
     *
     * This function returns the reference where the newNode was added
     *
     * @param data element to be added to this tree
     * @param node node at which the recursive call is made
    **/
    private BSTNode add(E data, BSTNode node) {
        if (node == null) {
            added = true;
            return new BSTNode(data);
        }

        int compare = 0;
        compare = data.compareTo(node.data);

        if (compare < 0) {
            node.left = add(data, node.left);
        } else if (compare > 0) {
            node.right = add(data, node.right);
        } else {
            added = false;
        }
        return node;
    }

    /**
     * Removes an element from this tree if it is present.
     * Returns true if this tree contained the element
     * 
     * @param o object to be removed from this tree, if present
     * @return true if this set contained the specified element
     * @throws NullPointerException if the specified element is null
     */
    @SuppressWarnings("unchecked")
    public boolean remove(Object o) {
        if (o == null) {
            throw new NullPointerException("This value is null.");
        }
        if (!(o instanceof Comparable)) {
            throw new ClassCastException("The object can't be compared.");
        }
        found = false;
        E data = (E) o;
        root = removeHelper(data, root);

        if (found) {
            size--;
            height = heightCalculator(root);
        }
        return found;
    }

    /**
     * The recursive implementation of remove method.
     *
     * This function recursively finds and removes the node containing the target element.
     * Returns the deleted nodes' reference to the caller.
     *
     * @param data object to be removed from this tree, if present
     * @param node node at which the recursive call is made
    **/
    public BSTNode removeHelper(E data, BSTNode node) {
        if (node == null) {
            found = false;
            return node;
        }

        int compare = 0;
        compare = data.compareTo(node.data);

        if (compare < 0) {
            node.left = removeHelper(data, node.left);
        } else if (compare > 0) {
            node.right = removeHelper(data, node.right);
        } else {
            node = removeNode(node);
            found = true;
        }
        return node;
    }

    /**
     * The recursive implementation of remove method which performs the removal.
     *
     * @param node the item to be removed from this tree
     * @return a reference to the node itself, or to the modified subtree
    **/

    private BSTNode removeNode(BSTNode node) {
        E data;
        if (node.left == null) {
            return node.right;
        } else if (node.right == null) {
            return node.left;
        }
        else {
            data = getPredecessor(node.left);
            node.data = data;

            node.left = removeHelper(data, node.left);

            return node;
        }
    }

    /**
     * Returns the information held in the rightmost node of subtree
     *
     * @param subtree root of the subtree within which to search for the rightmost node
     * @return returns data stored in the rightmost node of subtree
     **/
    private E getPredecessor(BSTNode subtree) {
        if (subtree == null) {
            throw new NullPointerException("Don't call this with an empty subtree.");
        }
        BSTNode temp = subtree;
        while (temp.right != null) {
            temp = temp.right;
        }
        return temp.data;
    }

    /**
     * Calculates the height of the BST
     * The height is 0 when the BST is empty
     * 
     * @return height of the BST
    **/
    private int heightCalculator(BSTNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(heightCalculator(node.left), heightCalculator(node.right));
    }

    /**
     * Clears the BST and returns it to its default state
    **/
    public void clear() {
        this.root = null;
        this.size = 0;
        this.height = 0;
    }

    /**
     * Check if an object is contained within the BST
     * @return if the object is contained or not
    **/
    @SuppressWarnings("unchecked")
    public boolean contains(Object o) {
        //check null
        if (o == null) {
            throw new NullPointerException("This value is null.");
        }

        //check if they are the same type
        if (!(o instanceof Comparable)) {
            throw new ClassCastException("The object can't be compared.");
        }

        E data = (E) o;
        return containsHelper(data, root);
    }

    /**
     * The actual recursive function of contains
     * Checks through BST to see if it contains the data we are searching for
     * @return If the data is contained within BST
    **/
    public boolean containsHelper(E data, BSTNode node) {
        if (node == null) {
            return false;
        }

        int compare = 0;
        compare = data.compareTo(node.data);

        if (compare < 0) {
            return containsHelper(data, node.left);
        } else if (compare > 0) {
            return containsHelper(data, node.right);
        } else {
            return true;
        }
        
    }

    /**
     * Grabs the size
     * @return the size of the BST
    **/
    public int size() {
        return size;
    }

    /**
     * Grabs the root
     * @return the root of the BST
    **/
    public BSTNode root() {
        return root;
    }

    /**
     * Checks if BST is empty
     * @return whether or not its empty
    **/
    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Grabs the height
     * An empty tree has a height of 0
     * @return the height of the BST
    **/
    public int height() {
        return height;
    }

    /**
     * Returns an iterator over the elements in ascending order (inorder traversal)
     *
     * @return an iterator that performs inorder traversal
    **/

    public Iterator<E> iterator() {
        return new inorderIterator();
    }

    /**
     * Returns an iterator over the elements in this tree through preorder traversal
     *
     * @return an iterator that performs preorder traversal
    **/

    public Iterator<E> preorderIterator() {
        return new preorder();
    }

    /**
     * Returns an iterator over the elements in this tree through postorder traversal
     *
     * @return an iterator that performs postorder traversal
    **/
    public Iterator<E> postorderIterator() {
        return new postorder();
    }

    /**
     * The implementation for the inorder iterator
     * Goes from left -> root -> right
     * next(), hasNext() return results in constant time 
     * The constructor stores everything in a linear structure
     * 
     * @return inorderIterator the inorder iterator
    **/
    public class inorderIterator implements Iterator<E> {
        Queue<E> values = new ArrayDeque<E>(size);

        //Constructor for the inorder iterator
        public inorderIterator() {
            inorderIter(root);
        }

        /*
         * Private class within the inorder iterator
         * Perhaps a recusive search through the BST in the order of:
            left -> root -> right
         *
         * @param node the current node within the traversal
        */

        private void inorderIter(BSTNode node) {
            if (node == null) {
                return;
            }
            inorderIter(node.left);
            values.offer(node.data);
            inorderIter(node.right);
        }

        /*
         * Checks if there is a next element in the iteration
         *
         * @return if there are more elements
        */
        public boolean hasNext() {
            return !values.isEmpty();
        }

        /*
         * Goes to the next element in the BST and returns that element.
         * 
         * @return the next element
         * @throws NoSuchElementException if there aren't any more elements
        */
        public E next() {
            if (values.isEmpty()) {
                throw new NoSuchElementException("Nothing more");
            }
            return values.poll();
        }
    }

    /**
     * The implementation for the preorder iterator
     * Goes from root -> left -> right
     * next(), hasNext() return results in constant time 
     * The constructor stores everything in a linear structure
     * 
     * @return preorder the preorder iterator
    **/
    public class preorder implements Iterator<E> {
        Queue<E> values = new ArrayDeque<E>(size);

        //Constructor for the preorder iterator
        public preorder() {
            preorderIter(root);
        }

        /*
         * Private class within the preorder iterator
         * Perhaps a recusive search through the BST in the order of:
            root -> left -> right
         *
         * @param node the current node within the traversal
        */
        private void preorderIter(BSTNode node) {
            if (node == null) {
                return;
            }
            values.offer(node.data);
            preorderIter(node.left);
            preorderIter(node.right);
        }

        /*
         * Checks if there is a next element in the iteration
         *
         * @return if there are more elements
        */
        public boolean hasNext() {
            return !values.isEmpty();
        }


        /*
         * Goes to the next element in the BST and returns that element.
         * 
         * @return the next element
         * @throws NoSuchElementException if there aren't any more elements
        */
        public E next() {
            if (values.isEmpty()) {
                throw new NoSuchElementException("Nothing more");
            }
            return values.poll();
        }
    }

    /**
     * The implementation for the postorder iterator
     * Goes from left -> right -> root
     * next(), hasNext() return results in constant time 
     * The constructor stores everything in a linear structure
     * 
     * @return postorder the postorder iterator
    **/
    public class postorder implements Iterator<E> {
        Queue<E> values = new ArrayDeque<E>(size);

        //The constructor for the postorder iterator
        public postorder() {
            postorderIter(root);
        }

        /*
         * Private class within the postorder iterator
         * Perhaps a recusive search through the BST in the order of:
            left -> right -> root
         *
         * @param node the current node within the traversal
        */
        private void postorderIter(BSTNode node) {
            if (node == null) {
                return;
            }
            postorderIter(node.left);
            postorderIter(node.right);
            values.offer(node.data);
        }

        /*
         * Checks if there is a next element in the iteration
         *
         * @return if there are more elements
        */
        public boolean hasNext() {
            return !values.isEmpty();
        }

        /*
         * Goes to the next element in the BST and returns that element.
         * 
         * @return the next element
         * @throws NoSuchElementException if there aren't any more elements
        */
        public E next() {
            if (values.isEmpty()) {
                throw new NoSuchElementException("Nothing more");
            }
            return values.poll();
        }
    }

    /**
     * Grabs the element in that index of the BST
     * Uses an iterator to keep on traveling through the BST until the element is grabbed.
     *
     * @param index the index where the element we want to grab resides
     * @return the element in the index specified
     * @throws IndexOutOfBoundsException if the index is out of the range
    **/
    public E get(int index) {
        //Checks if the index is within bounds
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index is out of range");
        }
        //Makes a new inorder iterator
        Iterator<E> itr = iterator();
        for (int i = 0; i < index; i++) {
            itr.next();
        }
        return itr.next();
    }

    /**
     * Returns the least element in the tree greater than or equal to a given element
     * If the element doesn't exist, return null.
     *
     * @param e we find the ceiling of this element within the BST.
     * @return the least element >= e, or null if it doesn't exist.
     * @throws NullPointerException if e is null
     * @throws ClassCastException if e can't be compared
    */
    public E ceiling(E e) {
        //Checks if e is null or can't be compared
        if (e == null) {
            throw new NullPointerException("The element can't be null");
        }
        if (!(e instanceof Comparable)) {
            throw new ClassCastException("The object can't be compared.");
        }
        return ceilingHelper(e, root, null);
    }

    /**
     * The actual recursive helper method for the ceiling operation.
     * Checks if we should check the left or right depending on if it's bigger or smaller than the given element.
     * --> Left if bigger
     * --> Right if smaller
     * If it was equal just return the node data we are on which should be the same as {@code e}
     *
     * @param e we find the ceiling of this element within the BST.
     * @param node the current node in the traversal
     * @param closest the best option for the ceiling currently
     * @return the value of the ceiling
    **/
    public E ceilingHelper(E e, BSTNode node, E closest) {
        //If the node is null return the best option
        if (node == null) {
            return closest;
        }

        //Store the compare with the other node here
        int compare = 0;
        compare = e.compareTo(node.data);

        if (compare > 0) {
            //if e > node.data, we should check to the right to find nodes with bigger values
            return ceilingHelper(e, node.right, closest);
        } else if (compare < 0) {
            //The node is the best option so far but we should check left if there is a closer value
            return ceilingHelper(e, node.left, node.data);
        } else {
            //Matches with the given element
            return node.data;
        }
        
    }

    /**
     * Returns the greatest element in the tree less than or equal to a given element
     * If the element doesn't exist, return null.
     *
     * @param e we find the floor of this element within the BST.
     * @return the greatest element <= e, or null if it doesn't exist.
     * @throws NullPointerException if e is null
     * @throws ClassCastException if e can't be compared
    */
    public E floor(E e) {
        //Checks if e is null or can't be compared
        if (e == null) {
            throw new NullPointerException("The element can't be null");
        }
        if (!(e instanceof Comparable)) {
            throw new ClassCastException("The object can't be compared.");
        }
        return floorHelper(e, root, null);
    }

    /**
     * The actual recursive helper method for the floor operation.
     * Checks if we should check the left or right depending on if it's bigger or smaller than the given element.
     * --> Left if smaller
     * --> Right if bigger
     * If it was equal just return the node data we are on which should be the same as {@code: e}
     *
     * @param e we find the floor of this element within the BST.
     * @param node the current node in the traversal
     * @param closest the best option for the floor currently
     * @return the value of the floor
    **/
    public E floorHelper(E e, BSTNode node, E closest) {
        //If the node is null return the best option
        if (node == null) {
            return closest;
        }

        //Store the compare with the other node here
        int compare = 0;
        compare = e.compareTo(node.data);

        if (compare < 0) {
            //if e < node.data, we should check to the left to find nodes with smaller values
            return floorHelper(e, node.left, closest);
        } else if (compare > 0) {
            //The node is the best option so far but we should check right if there is a closer value
            return floorHelper(e, node.right, node.data);
        } else {
            //Matches with the given element
            return node.data;
        }
        
    }    

    /**
     * Returns the least element in the tree greater than a given element
     * If the element doesn't exist, return null.
     *
     * @param e we find the node higher than this element within the BST.
     * @return the least element > e, or null if it doesn't exist.
     * @throws NullPointerException if e is null
     * @throws ClassCastException if e can't be compared
    */
    public E higher(E e) {
        //Checks if e is null or can't be compared
        if (e == null) {
            throw new NullPointerException("The element can't be null");
        }
        if (!(e instanceof Comparable)) {
            throw new ClassCastException("The object can't be compared.");
        }
        return higherHelper(e, root, null);
    }

    /**
     * The actual recursive helper method for the higher operation.
     * Checks if we should check the left or right depending on if it's bigger or smaller than the given element.
     * --> Left if bigger
     * --> Right if smaller
     *
     * @param e we find the node higher than this element within the BST.
     * @param node the current node in the traversal
     * @param closest the best option for the higher element currently
     * @return the value of the higher element
    **/
    public E higherHelper(E e, BSTNode node, E closest) {
        //If the node is null return the best option
        if (node == null) {
            return closest;
        }

        //Store the compare with the other node here
        int compare = 0;
        compare = e.compareTo(node.data);

        if (compare >= 0) {
            //if e > node.data, we should check to the right to find nodes with bigger values
            return higherHelper(e, node.right, closest);
        } else if (compare < 0) {
            //The node is the best option so far but we should check left if there is a closer value
            return higherHelper(e, node.left, node.data);
        }
        return closest;
    }

    /**
     * Returns the greatest element in the tree less than a given element
     * If the element doesn't exist, return null.
     *
     * @param e we find the node lower than this element within the BST.
     * @return the greatest element < e, or null if it doesn't exist.
     * @throws NullPointerException if e is null
     * @throws ClassCastException if e can't be compared
    */
    public E lower(E e) {
        //If the node is null return the best option
        if (e == null) {
            throw new NullPointerException("The element can't be null");
        }
        if (!(e instanceof Comparable)) {
            throw new ClassCastException("The object can't be compared.");
        }
        return lowerHelper(e, root, null);
    }

     /**
     * The actual recursive helper method for the lower operation.
     * Checks if we should check the left or right depending on if it's bigger or smaller than the given element.
     * --> Left if smaller
     * --> Right if bigger
     *
     * @param e we find the node lower than this element within the BST.
     * @param node the current node in the traversal
     * @param closest the best option for the lower element currently
     * @return the value of the lower element
    **/
    public E lowerHelper(E e, BSTNode node, E closest) {
        //If the node is null return the best option
        if (node == null) {
            return closest;
        }

        //Store the compare with the other node here
        int compare = 0;
        compare = e.compareTo(node.data);

        if (compare < 0) {
            //if e < node.data, we should check to the left to find nodes with smaller values
            return lowerHelper(e, node.left, closest);
        } else if (compare > 0) {
            //The node is the best option so far but we should check right if there is a closer value
            return lowerHelper(e, node.right, node.data);
        }
        return closest;
    } 

    /**
     * Return the smallest element currently in the tree.
     * 
     * @return the first element
     * @throws NoSuchElementException if the tree is empty
    **/
    public E first() {
        //null check
        if (root == null) {
            throw new NoSuchElementException("The tree is empty.");
        }
        //The smallest/first node would be the node in the very left
        BSTNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }

    /**
     * Return the biggest element currently in the tree.
     * 
     * @return the last element
     * @throws NoSuchElementException if the tree is empty
    **/
    public E last() {
        //null check
        if (root == null) {
            throw new NoSuchElementException("The tree is empty.");
        }
        //The smallest/first node would be the node in the very left
        BSTNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    /**
     * Compares the specific element with the tree for equality.
     *      Checks if the object is the same as this BST
     *      Returns false if the object is null, not a BST, or has unequal sizes to this BST
     *      Iterates through both BSTs and makes sure each element is the same.
     * @param obj object which should be compared for equality.
     * @return true if the specified object is the same as the tree.
    **/
    @Override
    @SuppressWarnings("unchecked")
    public boolean equals(Object obj) {
        //Checks if they are the same thing
        if (this == obj) {
            return true;
        }
        //Makes sure object is a BST and that it isn't null
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof BST)) {
            return false;
        }

        //Checks if the sizes are equal
        BST<E> other = (BST<E>) obj;
        if (size != other.size()) {
            return false;
        }


        //Iterates through both BSTs
        Iterator<E> itr = this.iterator();
        Iterator<E> otherItr = other.iterator();

        E current = null;
        E otherCurrent = null;

        //Compares each element in the BST with the other BST to see if any are different
        while (itr.hasNext()) {
            current = itr.next();
            otherCurrent = otherItr.next();
            if (!current.equals(otherCurrent)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns a string representation of the tree
     * All elements are sorted and closed by square brackets.
     *
     * @return a string representation of the tree
    */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        //Iterates through the BST and combines it together in a string
        Iterator<E> itr = this.iterator();
        while (itr.hasNext()) {
            sb.append(itr.next());
            if (itr.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
    
    /**
     * Returns a string representation of the tree showing the tree structure.
     * Uses indentation and {@code |--} to seperate each path and show the hierarchy
     *
     * @return a tree formatted string representation
    **/
    public String toStringTreeFormat() {
        StringBuffer sb = new StringBuffer();
        toStringTree(sb, root, 0);
        return sb.toString();
    }

    /**
     * The actual recursive helper function for creating a tree formatted string.
     *
     * @param sb the string buffer to create the final string
     * @param node the current node in the traversal
     * @param level the current depth in the BST
    **/
    private void toStringTree(StringBuffer sb, BSTNode node, int level) {
        //If the level is above 0 make sure to put a indentation and a additional string |--
        if (level > 0) {
            for (int i = 0; i < level - 1; i++) {
                sb.append("   ");
            }
            sb.append("|--");
        }
        //If the node is null make sure to initialize it so
        if (node == null) {
            sb.append("null\n");
            return;
        }
           
        sb.append(node.data + "\n");

        //display left subtree
        toStringTree(sb, node.left, level + 1);

        //display right subtree
        toStringTree(sb, node.right, level + 1);

    }
}
