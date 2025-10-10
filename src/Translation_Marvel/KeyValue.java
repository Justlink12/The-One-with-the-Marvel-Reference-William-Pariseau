package Translation_Marvel;

public class KeyValue {

	private String key;  // the first word, in English
	private String english;
	private String korean;
	private String german;
	private String spanish;
	private String french;
	private String japanese;
	private String mandarin;
	private String russian;
	private String arabic;
	private String hindi;
	
	/**
	 * Constructor of KeyValue object
	 * @param The list of words for parsing translations out to their respective language variables
	 */
	public KeyValue(String[] word_In)
	{
		key = word_In[0];
		english = word_In[0];
		korean = word_In[1];
		german = word_In[2];
		spanish = word_In[3];
		french = word_In[4];
		japanese = word_In[5];
		mandarin = word_In[6];
		russian = word_In[7];
		arabic = word_In[8];
		hindi = word_In[9];
	}
	
	/**
	 * Retrieves key
	 */
	public String key()
	{
		return key;
	}
	
	/**
	 * Retrieves english word
	 */
	public String english()
	{
		return "English: " + english;
	}
	
	/**
	 * Retrieves korean word
	 */
	public String korean()
	{
		return "Korean: " + korean;
	}
	
	/**
	 * Retrieves german word
	 */
	public String german()
	{
		return "German: " + german;
	}
	
	/**
	 * Retrieves spanish word
	 */
	public String spanish()
	{
		return "Spanish: " + spanish;
	}
	
	/**
	 * Retrieves french word
	 */
	public String french()
	{
		return "French: " + french;
	}
	
	/**
	 * Retrieves japanese word
	 */
	public String japanese()
	{
		return "Japanese: " + japanese;
	}
	
	/**
	 * Retrieves mandarin word
	 */
	public String mandarin()
	{
		return " Mandarin: " + mandarin;
	}
	
	/**
	 * Retrieves russian word
	 */
	public String russian()
	{
		return " Russian: " + russian;
	}
	
	/**
	 * Retrieves arabic word
	 */
	public String arabic()
	{
		return "Arabic: " + arabic;
	}
	
	/**
	 * Retrieves hindi word
	 */
	public String hindi()
	{
		return "Hindi: " + hindi;
	}
	
	/**
	 * Retrieves all the translations of the key
	 */
	public String allValues()
	{
		String allValues = english() + ", " + korean() + ", " + german() + ", " + spanish() + ", " + french() + ", " + japanese() + ", " + mandarin() + ", " + russian() + ", " + arabic() + ", " + hindi(); 
		return allValues;
	}
}
