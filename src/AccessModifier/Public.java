package AccessModifier;

//Public--> Can be access any where
//within the class
//outside of class
//within the package
//outside the package

public class Public extends B{

	public static void main(String []args) {
		
		Public obj = new Public();
		int output = obj.x;
		System.out.println("Value of x is: " + output);
		obj.b1();
		
	}

}
