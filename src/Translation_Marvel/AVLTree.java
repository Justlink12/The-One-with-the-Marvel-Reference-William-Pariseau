/**
 * 
 */
package Translation_Marvel;

/**
 * 
 */
public class AVLTree {

	private AVLNode root;
	private int count;
	
	/**
	 * Constructor
	 */
	public AVLTree() {
		root = null;
		count = 0;
//		print("AVL Tree ready!");
	}
	
	public void add(KeyValue eng) {
		root = add(eng, root); // maybe
		count += 1;
	}
	
	//* TODO: Change the eng (and arabic) to be the right data */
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
	
	private AVLNode rightRotation(AVLNode root) {
		/*AVLNode temp = root.left();
		root.setLeft(temp.right());
		temp.setRight(root);*/
		
		AVLNode temp = root.left();
		AVLNode temp2 = temp.right();
		
		temp.setRight(root);
		root.setLeft(temp2);
		
		
		root.setHeight(1 + Math.max(getHeight(root.left()), getHeight(root.right())));
		temp.setHeight(1 + Math.max(getHeight(temp.left()), getHeight(temp.right())));
		
		return temp; 
	}
	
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
	
	private int getHeight(AVLNode root) {
		if (root == null) {
			return 0;
		}
		return root.height();
	}
	
	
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
					addTo = "BLANK No-Translation";
					break;
			}
			String[] justWord = addTo.split(" ");
			trans = trans + justWord[1] + " ";
		}
		return trans;
	}
	
	private AVLNode findWord(AVLNode nd, String key)
	{
		//key = key.toLowerCase();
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
	
	public void printInorder() {
		printInorder(root);
	}
	
	// Just print keys...
	private void printInorder(AVLNode root) {
		if (root == null) {
			return;
		}
		//LVR
		printInorder(root.left());
		System.out.print(root.getData().key() + " ");
		printInorder(root.right());
	}
	
	public void printPreorder() {
		printPreorder(root);
	}
	
	private void printPreorder(AVLNode root) {
		if (root == null) {
			return;
		}
		//VLR
		System.out.print(root.getData().key() + " ");
		printPreorder(root.left());
		printPreorder(root.right());
	}
	
	public void printPostorder() {
		printPostorder(root);
	}
	
	private void printPostorder(AVLNode root) {
		if (root == null) {
			return;
		}
		//VLR
		printPostorder(root.left());
		printPostorder(root.right());
		System.out.print(root.getData().key() + " ");
	}
	
	public AVLNode root() {
		return root;
	}
	
	public int count() {
		return count;
	}
}
