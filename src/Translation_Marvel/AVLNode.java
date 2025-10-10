package Translation_Marvel;

public class AVLNode {
	private KeyValue data;  // TODO: Currently missing get/set
	//private String data; // TODO: ultimately, we need more data

	private AVLNode left;
	private AVLNode right;
	private int height;
	
	/**
	 * Constructor
	 * @param The keyValue object being added to the node
	 * 
	 */
	public AVLNode(KeyValue entry)
	{
		this.data = entry; 
		this.height = 1;
	}
	
	/**
	 * This method will get the left node child of the node
	 * @return the left child node of the the node;
	 */
	public AVLNode left() { 
		return left;
	}
	
	/**
	 * This method will set the left child node of the node
	 */
	public void setLeft(AVLNode left) {
		this.left = left;
	}
	
	/**
	 * This method will get the right node child of the node
	 * @return the right child node of the the node;
	 */
	public AVLNode right() {
		return right;
	}
	
	/**
	 * This method will set the right child node of the node
	 */
	public void setRight(AVLNode right) {
		this.right = right;
	}
	
	/**
	 * This method will get the height of the node
	 * @return the height of the node
	 */
	public int height() { 
		return height;
	}
	
	/**
	 * This method will set the height of the node
	 */
	public void setHeight(int height) {
		this.height = height;
	}
	
	/**
	 * This method will get the key value data of the node
	 * @return the key value data of the node
	 */
	public KeyValue getData() {
		return data;
	}
}
