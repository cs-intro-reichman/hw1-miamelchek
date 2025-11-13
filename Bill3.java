/* Good job */

// Splits a restaurant bill evenly among three diners.
public class Bill3 {
	public static void main(String[] args) {
		// input of the names
	    String name1 = args[0];
		String name2 = args[1];
		String name3 = args[2];
		// input of the bill
		int money = Integer.parseInt(args[3]);
		// spliting the bill and ceiling it
		double pay = Math.ceil(money/ 3.0); //payEach would be a better name
		System.out.print("Dear " + name3 + ", " + name2 + ", and " + name1 + ": pay " + pay + " Shekels each.");  
	}
}
