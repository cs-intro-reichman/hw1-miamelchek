/* Feedback: 
 * Your code is very clear and easy to follow. 
 * The practice of clean coding is very important, especially when 
 * writing longer programs. Keep it up:)
 */

// Represents the hh:mm time format using an AM/PM format. 
public class TimeFormat {
	public static void main(String[] args) {
		// In Java, the command-line arguments args[0], args[1], ... are represented
		// each by a string. In this program, the single "hh:mm" input is represented
		// by the single command-line string argument args[0]. 
		//   
		// The following statement handles the hours part of the input.
		// It concatenates the empty string "" with the leftmost hour-digit. 
		// It then concatenates the resulting string with the rightmost hour-digit,
		// and then uses parseInt to cast the resulting string as an int.
		int hours = Integer.parseInt("" + args[0].charAt(0) + args[0].charAt(1));
		// Does the same with the minutes part of the input.
		int minutes = Integer.parseInt("" + args[0].charAt(3) + args[0].charAt(4));
		// seting an extra string in case that the number that they give us is one digit number
		String addIntegerMinutes= "";
		// בדיקה של הקלט של השעות ולפי זה נקבע את זה בוקר או ערב
		String time = "AM";
		if (hours >= 12) {
			time = "PM";
		}
		// במידה והשעה היא מעל 12 צריך לשנות ולהחזיר את זה לטווח בין 0-12
		int correctHour = hours;
		if (hours > 12) {
			correctHour = hours - 12;
		} 
		// מטפלים באפס כיון שלא נרצה שהקוד יציג אותו כשני ספרות או כ12
		if (hours == 0) {
			correctHour = 0;
		}
		// במידה והדקות הם ספרה אחת כלומר מתחת ל10 נרצה שיציג את זה כשתי ספרות ולכן נוסיף 0
		if (minutes<10) {
			addIntegerMinutes = "0";
		}
        System.out.println(correctHour + ":" + addIntegerMinutes + minutes + " " + time);

	}
}