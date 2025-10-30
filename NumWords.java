// Prints a given number using a hundreds, tens, and units notation.
public class NumWords {
	public static void main(String args[]) {
		int num = Integer.parseInt(args[0]);
		int hundreds = num/100;
		// module the number will give us the tens and then we will divide in 10 to see how many do we have
		int ten = (num%100)/10;
		// the module of 10 will give use the number of ones
		int ones = num%10;
		System.out.println( hundreds + " hundreds, " + ten + " tens, and " + ones + " ones." );

	}
}
