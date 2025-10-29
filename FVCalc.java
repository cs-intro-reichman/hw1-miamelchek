// Computes the future value of a saving investment.
public class FVCalc {
	public static void main(String[] args){
		// getting input of the values
		int currentValue = Integer.parseInt(args[0]);
		double rate = Double.parseDouble(args[1]);
		int yearsNum = Integer.parseInt(args[2]);
		//rate/100 to make is a %
		double futureValue = currentValue * Math.pow(1+ rate/100, yearsNum);
		System.out.println("after " + yearsNum + " years, $" + currentValue + " saved at " + rate + "% will yield $" + (int)(futureValue ));

	}
}