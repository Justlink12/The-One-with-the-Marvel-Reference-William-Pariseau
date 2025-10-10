/**
 * 
 */
package Translation_Marvel;


public class AVLTree {

	private AVLNode root;
	private int count;
	
	/**
	 * Constructor
	 */
	public AVLTree() {
		root = null;
		count = 0;
		System.out.println("AVL Tree created! Please enjoy the program!");
	}
	
	/**
	 * This method will call the add method in the AVL Tree class
	 * @param User entered word
	 */
	public void add(KeyValue eng) {
		root = add(eng, root);
		//Increase the count of unique words in the AVL Tree
		count += 1;
	}
	
	/**
	 * This method will add the word provided by the user (Recursive)
	 * @param User entered word
	 * @param Trees root
	 * @return The root
	 */
	private AVLNode add(KeyValue key, AVLNode root) {
		// if duplicate key, return false
		// else add and return true
		
		AVLNode nd = new AVLNode(key); // TODO: revise node
		if (root == null) {  // aka an empty tree
			//count += 1;
			return nd;
		} else if (nd.getData().key().compareTo(root.getData().key()) < 0) {
			// if it is less, add it to the lefthand sided
			root.setLeft(add(key, root.left()));
		} else if (nd.getData().key().compareTo(root.getData().key()) > 0) {
			root.setRight(add(key, root.right()));
		} else { // it is equal
			count -= 1;
			return root;
		}

		// update the height
		root.setHeight(1 + Math.max(getHeight(root.left()), getHeight(root.right())));
		
		// check the  balance here (checks difference)
		int balance = getBalance(root);
		
		// note that when adding, need to do some comparison
		if (balance > 1) { // TODO: 
			if(nd.getData().key().compareTo(root.left().getData().key()) > 0)
			{
				root.setLeft(leftRotation(root.left()));
			}
			return rightRotation(root);
		}
		else if (balance < -1)
		{
			if(nd.getData().key().compareTo(root.right().getData().key()) < 0)
			{
				root.setRight(rightRotation(root.right()));
			}
			return leftRotation(root);
		}
		return root;
	}
	
	/**
	 * This method will rotate the nodes around the specified root node in the right direction
	 * @param Current root node
	 * @return the new root node of the rotated nodes (not always the actual root of the tree)
	 */
	private AVLNode rightRotation(AVLNode root) {	
		AVLNode temp = root.left();
		AVLNode temp2 = temp.right();
		
		temp.setRight(root);
		root.setLeft(temp2);
		
		
		root.setHeight(1 + Math.max(getHeight(root.left()), getHeight(root.right())));
		temp.setHeight(1 + Math.max(getHeight(temp.left()), getHeight(temp.right())));
		
		return temp; 
	}
	
	/**
	 * This method will rotate the nodes around the specified root node in the left direction
	 * @param Current root node
	 * @return the new root node of the rotated nodes (not always the actual root of the tree)
	 */
	private AVLNode leftRotation(AVLNode root) {
		AVLNode temp = root.right();
		AVLNode temp2 = temp.left();
		
		temp.setLeft(root);
		root.setRight(temp2);
		
		root.setHeight(1 + Math.max(getHeight(root.left()), getHeight(root.right())));
		temp.setHeight(1 + Math.max(getHeight(temp.left()), getHeight(temp.right())));
		
		return temp; 
	}
	/**
	 * Calculates LEFT_HEIGHT - RIGHT HEIGHT
	 * 	if it is positive, the left is taller
	 * 	if it is negative, the right is taller
	 * 	else it is perfectly balanced, as all things should be
	 * @param root
	 * @return a negative or positive number.
	 */
	private int getBalance(AVLNode root) {
		if (root == null) {
			return 0;
		}
		return getHeight(root.left()) - getHeight(root.right());
	}
	
	/**
	 * This method will retrieve the height of the specified node
	 * @param The node which the height of is needed
	 * @return height of the node
	 */
	private int getHeight(AVLNode root) {
		if (root == null) {
			return 0;
		}
		return root.height();
	}
	
	/**
	 * This method will search the tree for a user specified word.
	 * @param User entered word
	 * @return the translations of the word or report the absence of the word from the dictionary
	 */
	public String search(String word)
	{
		AVLNode wordNode = findWord(root, word);
		String out = " ";
		if(wordNode == null)
		{
			out = "404: '"+ word +"' is not found in the entries. Please add it or try another term.";
		}
		else
		{
			out = wordNode.getData().allValues();
		}
		
		
		return out;
	}
	
	/**
	 * This method will translate the word in the specified language
	 * @param Word to  translate
	 * @param Language to translate to
	 * @return the translations of the word or report the absence of the word from the dictionary
	 */
	public String translate(String word, String lang)
	{
		String trans = "";
		String addTo = "";
		AVLNode wordNode = findWord(root, word);
		if(wordNode == null)
		{
			trans = trans + word + "(no translation) ";
		}
		else
		{
			switch(lang.toLowerCase())
			{
				case "korean":
					addTo = wordNode.getData().korean();
					break;
				case "german":
					addTo = wordNode.getData().german();
					break;
				case "spanish":
					addTo = wordNode.getData().spanish();
					break;
				case "french":
					addTo = wordNode.getData().french();
					break;
				case "japanese":
					addTo = wordNode.getData().japanese();
					break;
				case "mandarin":
					addTo = wordNode.getData().mandarin();
					break;
				case "arabic":
					addTo = wordNode.getData().arabic();
					break;
				case "hindi":
					addTo = wordNode.getData().hindi();
					break;
				default:
					addTo = "Language Not Available";
					break;
			}
			String[] justWord = addTo.split(" ");
			trans = trans + justWord[1] + " ";
		}
		return trans;
	}
	
	/**
	 * This method will search the tree for the node containing the desired key
	 * @param the node to be checked
	 * @param key being searched for
	 * @return the next node to check
	 */
	private AVLNode findWord(AVLNode nd, String key)
	{
		key = key.toLowerCase();
		if(nd == null)
		{
			return null;
		}
		
		if(nd.getData().key().compareTo(key)==0)
		{
			return nd;
		}
		if(nd.getData().key().compareTo(key) > 0)
		{
			return findWord(nd.left() , key);
		}
		
		else
		{
			return findWord(nd.right() , key);
		}

	}
	
	/**
	 * This method will call for the printInorder method in the AVLTree class
	 */
	public void printInorder() {
		printInorder(root);
	}
	
	/**
	 * This method will print out the trees node keys in inorder style
	 * @param The current node being checked
	 * @return Null
	 */
	private void printInorder(AVLNode root) {
		if (root == null) {
			return;
		}
		//LVR
		printInorder(root.left());
		System.out.print(root.getData().key() + " ");
		printInorder(root.right());
	}
	
	/**
	 * This method will call for the printPreorder method in the AVLTree class
	 */
	public void printPreorder() {
		printPreorder(root);
	}
	
	/**
	 * This method will print out the trees node keys in preorder style
	 * @param The current node being checked
	 * @return Null
	 */
	private void printPreorder(AVLNode root) {
		if (root == null) {
			return;
		}
		//VLR
		System.out.print(root.getData().key() + " ");
		printPreorder(root.left());
		printPreorder(root.right());
	}
	
	/**
	 * This method will call for the printPostorder method in the AVLTree class
	 */
	public void printPostorder() {
		printPostorder(root);
	}
	
	/**
	 * This method will print out the trees node keys in postorder style
	 * @param The current node being checked
	 * @return Null
	 */
	private void printPostorder(AVLNode root) {
		if (root == null) {
			return;
		}
		//VLR
		printPostorder(root.left());
		printPostorder(root.right());
		System.out.print(root.getData().key() + " ");
	}
	
	/**
	 * This method will return the root node of the tree
	 * @return Root of the tree
	 */
	public AVLNode root() {
		return root;
	}
	
	/**
	 * This method will return the number of nodes in the tree
	 * @return Number of nodes in tree
	 */
	public int count() {
		return count;
	}
}
