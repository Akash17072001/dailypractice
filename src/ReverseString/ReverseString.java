package ReverseString;

public class ReverseString {
	public static void main (String args[]) {
		String str="MADAM";
		String Original=str;
		String Rev="";
		
		for (int i=str.length()-1;i>=0;i--) {
			Rev=Rev+str.charAt(i);
		}
		if(Rev.equals(Original)) {
		System.out.println("This Is Palindrome string");
		}
		else {
			System.out.println("This Is Not Palindrome String");
		}
	}

}
