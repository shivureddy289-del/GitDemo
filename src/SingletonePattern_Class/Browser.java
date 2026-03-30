package SingletonePattern_Class;

public class Browser {
	
	//1. Create a private static instance of the class

	private static Browser browser; //null // here i have created Browser variable we can call it as instance variable
	
	//2. Private constructor to prevent/avoid instantiation /or object
	private Browser() {
		
	}
	
	//3. public static getInstance method to provide access to the instance/Object
	public static Browser  getInstance() {
		
		if(browser==null) {
			synchronized(Browser.class){  // create a synchronized block
				if(browser==null) {
					browser=new Browser();	
				}
			}
		}
		
		return browser;
		
	}
	
	
	//if we want individual public method inside the class we can do that also
	public void displaymesg() {
		System.out.println("browser info");
		
	}
}
