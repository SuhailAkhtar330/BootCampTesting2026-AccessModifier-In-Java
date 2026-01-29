package AccessModifier;

//Private: access level within the class only
//It cannot be accessed from outside the class
class A {
	int x = 100;
}

public class Private {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//create object of class A
		A obj = new A();
		int output = obj.x;
		System.out.println("Output is: " +output);
				
		A ob = new A();
		ob.x = 110;
		System.out.println("Value of x is: " +ob.x);

	}

}
