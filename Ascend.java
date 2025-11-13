/* Feedback: 
 * Good job! Your code is clean and well-structured.
 */

// Generates three integer random numbers in a given range,
// and prints them in increasing order.
public class Ascend {
	public static void main(String[] args) {
		int lim = Integer.parseInt(args[0]);
		//קבלה של שלושה מספרים רנדומלים בתוך הגבול שנקלט מהמשתמש
		int a = (int)(Math.random() * lim);
		int b = (int)(Math.random() * lim);
		int c = (int)(Math.random() * lim);
		System.out.println( a + " " + b + " " + c );
		//מציאת המינימום והמקשימום באמצעות הפונקציות ואז חישוב האיבר האמצעי
		int min = Math.min(a, Math.min(b,c));
		int max = Math.max(a, Math.max(b,c));
		int mid = a + b + c - min - max;
		System.out.println( min + " " + mid + " " + max );


	}
}
