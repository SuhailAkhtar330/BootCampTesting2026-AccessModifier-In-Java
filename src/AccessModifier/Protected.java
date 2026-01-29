package AccessModifier;

//Protected
// can be access within the class
// can be access within the package
// can be access outside of the package using inheritance

public class Protected extends B {

	
	{
		Protected obj = new Protected();
		int output = obj.z;
		System.out.println("Value of z is: "+output);
		obj.ProtectedMethod();
	}
	
	
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
//	}

}
