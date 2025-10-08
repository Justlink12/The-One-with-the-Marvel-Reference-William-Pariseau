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
	
	public String key()
	{
		return key;
	}
	
	public String english()
	{
		return "English: " + english;
	}
	
	public String korean()
	{
		return "Korean: " + korean;
	}
	
	public String german()
	{
		return "German: " + german;
	}
	
	public String spanish()
	{
		return "Spanish: " + spanish;
	}
	
	public String french()
	{
		return "French: " + french;
	}
	
	public String japanese()
	{
		return "Japanese: " + japanese;
	}
	
	public String mandarin()
	{
		return " Mandarin: " + mandarin;
	}
	
	public String russian()
	{
		return " Russian: " + russian;
	}
	
	public String arabic()
	{
		return "Arabic: " + arabic;
	}
	
	public String hindi()
	{
		return "Hindi: " + hindi;
	}
	
	public String allValues()
	{
		String allValues = english() + ", " + korean() + ", " + german() + ", " + spanish() + ", " + french() + ", " + japanese() + ", " + mandarin() + ", " + russian() + ", " + arabic() + ", " + hindi(); 
		return allValues;
	}
}
