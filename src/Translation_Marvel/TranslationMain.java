package Translation_Marvel;

import java.io.*;
import java.util.*;

public class TranslationMain {
	
	AVLTree wordTree;
	List<KeyValue> keys = new ArrayList<>();
	String[] languages = {"Korean", "German", "Spanish", "French", "Japanese", "Mandarin", "Russian", "Arabic","Hindi"};
	

	public static void main(String[] args) {
		
		TranslationMain program = new TranslationMain();
		program.runProgram();
		
	}
	
	private void runProgram() {
		// make the tree!
		String userIn = " ";
		
		try(Scanner translate = new Scanner(new File("310_translations_ai.csv")))
		{
			//System.out.print(translate);
			translate.nextLine();
			while(translate.hasNextLine())
			{
				String[] cur_line = translate.nextLine().split(",");
				keys.add(new KeyValue(cur_line));
			}
			translate.close();
		}
		catch(IOException e)
		{
			System.out.println("lol");
		}
		
		wordTree = makeTree(keys);
		System.out.println(wordTree.count());
		Scanner input = new Scanner(System.in);
		while(!userIn.equalsIgnoreCase("exit"))
		{
			System.out.println("Please provide an instruction with correct format. For additional information, type 'info': ");
			userIn = input.nextLine();
			
			//userIn = userIn.toLowerCase();
			String[] user_split = userIn.split(" ");
			
			if(user_split[0].equalsIgnoreCase("t"))
			{
				user_split[0] = "translate";
			}
			
			if(user_split[0].equalsIgnoreCase("q") || user_split[0].equalsIgnoreCase("x"))
			{
				user_split[0] = "exit";
			}
			
			if(user_split[0].equals("?"))
			{
				user_split[0] = "info";
			}
			
			switch (user_split[0].toLowerCase())
			{
				case "add":
					try {
						add(input,user_split[1]);
					}
					catch(ArrayIndexOutOfBoundsException e) 
					{
						System.out.println("No word provided to add");
					}
					break;
			
				case "search":
					try 
					{
						//String isIt = wordTree.search(user_split[1]);
						System.out.println(search(user_split[1]));
					}
					catch (ArrayIndexOutOfBoundsException e) 
					{
						System.out.println("No word provided to search.");
					}	
					break;
					
				case "translate":
					translate(user_split, input);
					break;
					
				case "inorder":
					inorder();
					break;
					
				case "preorder":
					preorder();
					break;
					
				case "postorder":
					postorder();
					break;
					
				case "count":
					System.out.println(wordTree.count());
					break;
					
				case "info":
					info();
					break;
					
				case "exit":
					exit();
					userIn = "exit";
					break;
					
				default:
					System.out.println("Invalid command. Type in 'info' for a list of valid commands.");
					break;
				
			}
			System.out.println();
		}
		input.close();
		
		//String isIt = wordTree.search("her");
		//System.out.print(isIt);
		
		//wordTree.printPreorder();
		
		/*tree.add(keys.get(0));
		tree.add("a");
		tree.add("c");
		tree.add("b");
		tree.add("k");
		tree.add("l");
		tree.add("j");
		tree.add("e");
		tree.add("7");*/
		
	}


	/**
	 * This method will set up the tree that the program will use.
	 * @param words all the data from the input file, split properly
	 * @return the new tree
	 */
	private AVLTree makeTree(List<KeyValue> words) {
		AVLTree tree = new AVLTree();
		for(KeyValue k : words)
		{
			tree.add(k);
		}
		return tree;
	}
	
	private void add(Scanner trans, String eng)
	{
		int count = 1;
		String[] check = wordTree.search(eng).split(" ");
		if(!check[0].equals("404:"))
		{
			System.out.println("Word is already stored.");
			return;
		}
		String[] words = new String[languages.length+1];
		words[0] = eng.toLowerCase();
		KeyValue adding;
		for(String w : languages) {
			System.out.println("Provide the " + w + " translation of the word. Type 'translate exit' to leave");
			words[count] = trans.nextLine().toLowerCase();
			if(words[count].equalsIgnoreCase("translate exit"))
			{
				System.out.println("No word added to dictionary. Returning to main program.");
				return;
			}
			count++;
		}
		adding = new KeyValue(words);
		keys.add(adding);
		wordTree.add(adding);
		System.out.println("Word '" + words[0] + "' added!");
	}
	
	private String search(String word) {
		return wordTree.search(word);
	}
	
	private void translate(String[] userIn, Scanner trans)
	{
		int len = userIn.length;
		boolean isLang = false;
		String result = "'";
		if(len <= 2)
		{
			System.out.println("Not enough data provided. Please format as 'translate [language] [word] [word]...");
			return;
		}
		
		for(String L : languages)
		{
			if(userIn[1].equalsIgnoreCase(L))
			{
				isLang = true;
				break;
			}
		}
		
		if(!isLang)
		{
			System.out.println("Language is not provided in dictionary");
			return;
		}
		
		for(int i = 2; i < len; i++)
		{
			result += " "+userIn[i] + "";
		}
		
		result += "' in " + userIn[1] + " is ";
		
		for(int i = 2; i < len; i++)
		{
			result += (wordTree.translate(userIn[i], userIn[1]));
		}
		
		System.out.println(result);
	}
	
	private void inorder()
	{
		wordTree.printInorder();
	}
	
	private void preorder()
	{
		wordTree.printPreorder();
	}
	
	private void postorder()
	{
		wordTree.printPostorder();
	}
	
	private void info()
	{
		System.out.println("Available Commands:");
		System.out.println("Add [English Word] : Use to add a new word and its translations to the dictionary.");
		System.out.println("Search [English Word] : Use to retrieve all translations of the English word.");
		System.out.println("Translate (T) (t) [Language] [word] : Use to translate an English word to a specific language");
		System.out.println("Translate (T) (t) [Language] [word] [word] ... [word] : Use to translate a numerous amount of words at once in the provided order.");
		System.out.println("Inorder : Output all the terms in Inorder from AVL Tree");
		System.out.println("Preorder : Output all the terms in Preorder from AVL Tree");
		System.out.println("Postorder : Output all the terms in Postorder from AVL Tree");
		System.out.println("Count : Output the total amount of entries");
		System.out.println("Info (?) : You are here.");
		System.out.println("Exit (x) (q) : Close the program");
		
	}
	// info
	private void exit()
	{
		System.out.println("Program is now closed");
	}
	// exit
}
