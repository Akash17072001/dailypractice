package StringPrograms;

public class revstring {
	public static void main(String args[]) {
		String Name="madam";
		String Rev= new StringBuilder(Name).reverse().toString();
		System.out.println(Rev);
		if(Name.equals(Rev)) {
			System.out.print(" This Is Palindrone String ");
		}else {
			System.out.println("This Is Not Palindrone String");
		}
		
	}

}
