package SingletonePattern_Class;

public class TestBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		Browser myObj = Browser.getInstance();
//		System.out.println(myObj.hashCode());
//		
//		Browser myObj1 = Browser.getInstance();
//		System.out.println(myObj1.hashCode());
		
	   Browser.getInstance().displaymesg();
	}

}

// the pupose of singletone class is use to create only one instance of a class
// we can use it in multi-threading environment 
