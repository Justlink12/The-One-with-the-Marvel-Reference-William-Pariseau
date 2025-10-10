package Translation_Marvel;

import java.io.*;
import java.util.*;

/* Program: The One with the Marvel Reference
 * By: William Pariseau
 * 
 * Purpose: Create and AVL Tree that takes in a CSV File of words. These words
 * 	are listed with their translations to other languages. A user of this program will be 
 * 	able to search for terms, add new words and the translations, retrieve a translation 
 * 	for a single word in a specified language, and translate phrases in specified language.
 * 	Extra functions for the user are info, which provides commands and their purposes, and count
 * 	to show the number of entries.
 * 
 */



public class TranslationMain {
	
	//Declaring variables that are used throughout the main class
	AVLTree wordTree;
	List<KeyValue> keys = new ArrayList<>();
	
	/*Creating a string array of all languages (excludes English as it is also the key). Allows for more languages to be
	* added later without major modifications to the code.
	*/
	String[] languages = {"Korean", "German", "Spanish", "French", "Japanese", "Mandarin", "Russian", "Arabic","Hindi"};
	

	public static void main(String[] args) {
		TranslationMain program = new TranslationMain();
		program.runProgram();
		
	}
	
	private void runProgram() {
		//Initialization of String variable to handle user input
		String userIn = " ";
		
		//Scan in the CSV file and parse it out into keys and their values.
		try(Scanner translate = new Scanner(new File("310_translations_ai.csv")))
		{
			translate.nextLine();
			while(translate.hasNextLine())
			{
				//Split the current line so that each language is separated out into an array
				String[] cur_line = translate.nextLine().split(",");
				keys.add(new KeyValue(cur_line));
			}
			translate.close();
		}
		catch(IOException e)
		{
			System.out.println("File error");
		}
		
		//the list of keys is used for creating the nodes in the tree
		wordTree = makeTree(keys);
		
		//System.out.println(wordTree.count());
		
		//Create the scanner that handles the users inputs
		Scanner input = new Scanner(System.in);
		
		//While loop to keep the program running until the user uses the exit
		//or the other exit input options to quit the program
		while(!userIn.equalsIgnoreCase("exit"))
		{
			
			System.out.println("Please provide an instruction with correct format. For additional information, type 'info': ");
			
			userIn = input.nextLine();
			
			//Split the users input into separate items for checking
			//Since the entry must follow a specific format, this allows
			//for checks on if any entry has a wrong format
			String[] user_split = userIn.split(" ");
			
			//Check for the additional command types and turn them into a single
			//term for upcoming switch statements for translate, exit, and info.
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
			
			//Sets the command to lowercase for easier comparisons
			//in the switch statement
			switch (user_split[0].toLowerCase())
			{
				case "add":
					//This try statement ensures the user put a word
					//after the add command. Avoids a crash on improper entry
					try 
					{
						add(input,user_split[1]);
					}
					catch(ArrayIndexOutOfBoundsException e) 
					{
						System.out.println("No word provided to add");
					}
					break;
			
				case "search":
					//Similar implementation of the try from the add case
					try 
					{
						System.out.println(search(user_split[1]));
					}
					catch (ArrayIndexOutOfBoundsException e) 
					{
						System.out.println("No word provided to search.");
					}	
					break;
					
				case "translate":
					//The check for words is done in the function. This is due
					//to translation also being able to handle multiple terms
					//To avoid unnecessary redundancy, the check is done at the 
					//same time as the check for more than one term being available.
					translate(user_split);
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
				
				//Retrieves the count of words in the dictionary
				case "count":
					System.out.println(wordTree.count());
					break;
				
				//Info and exit are straight forward
				//Info is print statements of commands
				case "info":
					info();
					break;
				
				//Exit program
				case "exit":
					exit();
					userIn = "exit";
					break;
				//If any command that is invalid or lack on entry occurs
				default:
					System.out.println("Invalid command. Type in 'info' for a list of valid commands.");
					break;
				
			}
			System.out.println();
		}
		input.close();
		
		/**Test cases 
		* String isIt = wordTree.search("her");
		* System.out.print(isIt);
		*
		* wordTree.printPreorder();
		*
		* tree.add(keys.get(0));
		* tree.add("a");
		* tree.add("c");
		* tree.add("b");
		* tree.add("k");
		* tree.add("l");
		* tree.add("j");
		* tree.add("e");
		* tree.add("7");
		**/
		
	}


	/**
	 * This method will set up the tree that the program will use.
	 * @param List of keys for tree initial setup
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
	
	//Scanner is an argument to keep from closing the scanner from the run program method
	/**
	 * This method will add user specified terms and the words translations
	 * @param Scanner object used for user entries 
	 * @param The user defined term for adding to tree
	 */
	private void add(Scanner trans, String eng)
	{
		//Count starts at one to skip the English word
		//Due to it not being in the language array.
		//The English word is also the key, so using the
		//to set the English value works here.
		int count = 1;
		//Utilizes the search to see if to see if the english word
		//is already in the tree. If it is not in the tree,
		//the search method will return a string stating
		//"404: ...". The split is to isolate the 404
		String[] check = wordTree.search(eng).split(" ");
		//If 404 is not returned, that means the word is already stored,
		//so a new key should not be created
		if(!check[0].equals("404:"))
		{
			System.out.println("Word is already stored.");
			return;
		}
		//Create an array to store the translation of the word
		//in each language category. This is why languages is in an array,
		//as it allows this code to still work in the case another language becomes
		//supported later on
		String[] words = new String[languages.length+1];
		
		//Turns the user input into a lower case so searching later is easier
		words[0] = eng.toLowerCase();
		//Declare the key variable that will be created
		KeyValue adding;
		
		//Ask the user for each languages translation of the english word
		//By specifying the needed language, makes the experience
		//easier for the user
		for(String w : languages) {
			System.out.println("Provide the " + w + " translation of the word. Type 'translate exit' to leave");
			//The users translation is stored to the words array and set to lower case
			words[count] = trans.nextLine().toLowerCase();
			//If the user decides to cancel adding a term at any point during the process.
			if(words[count].equalsIgnoreCase("translate exit"))
			{
				System.out.println("No word added to dictionary. Returning to main program.");
				return;
			}
			count++;
		}
		//Instantiate the now keyvalue object
		adding = new KeyValue(words);
		//Add the new key to the key list (I think this is probably unnecessary as the tree is created)
		//However, since the list already exists and may be usable later, it can be in best interest
		//to keep it updated for later use
		keys.add(adding);
		//Add the new key to the tree
		wordTree.add(adding);
		//Let the user know that the word was added.
		System.out.println("Word '" + words[0] + "' added!");
	}
	
	/**
	 * This method will search the tree for a user specified word.
	 * @param User entered word
	 * @return the translations of the word or report the absence of the word from the dictionary
	 */
	private String search(String word) {
		return wordTree.search(word);
	}
	
	/**
	 * This method will translate user specified words or phrases to a specified language
	 * @param The user's specified language and word(s)
	 * @output The translated word or phrase in the specified language
	 */
	private void translate(String[] userIn)
	{
		//Variable holding the size of the String array of the users input
		int len = userIn.length;
		//Initialize the variable used for checking if a valid language is entered
		boolean isLang = false;
		//Initialize the String that is used for constructing the printed output
		String result = "'";
		//Checks if the was at least one term provided for translating
		if(len <= 2)
		{
			System.out.println("Not enough data provided. Please format as 'translate [language] [word] [word]...");
			return;
		}
		//Checks to see if the language chosen is in the valid translation language array
		for(String L : languages)
		{
			if(userIn[1].equalsIgnoreCase(L))
			{
				isLang = true;
				break;
			}
		}
		
		//If the language chosen is invalid choice, let's the user know and exits translation command
		if(!isLang)
		{
			System.out.println("Language is not provided in dictionary");
			return;
		}
		
		//Starting from the 3rd element (where the terms start in the array) and adding them to the output
		//string
		for(int i = 2; i < len; i++)
		{
			result += " "+userIn[i] + "";
		}
		//Once all terms are added, the in *language* is is added
		result += "' in " + userIn[1] + " is ";
		//Gets the translate of all english terms provided and adds them to output string
		//If the term has no dictionary translation, the output will be the english term
		//followed by notification of no translation available
		for(int i = 2; i < len; i++)
		{
			result += (wordTree.translate(userIn[i], userIn[1]));
		}
		//The output
		System.out.println(result);
	}
	
	/**
	 * This method will print out the trees node keys in inorder style
	 */
	private void inorder()
	{
		wordTree.printInorder();
	}
	
	/**
	 * This method will print out the trees node keys in preorder style
	 */
	private void preorder()
	{
		wordTree.printPreorder();
	}
	
	/**
	 * This method will print out the trees node keys in postorder style
	 */
	private void postorder()
	{
		wordTree.printPostorder();
	}
	
	/**
	 * This method will print out the user usable commands and how to format them
	 */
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
	
	/**
	 * This method will end the program
	 */
	private void exit()
	{
		System.out.println("Program is now closed");
	}

}
