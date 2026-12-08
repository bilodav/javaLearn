public class DayOfWeek {

  public static void main(String[] args) {
    int day = 2;

    System.out.println(
      "The day of the week for " + day + " is " + printDayOfWeek(day)
    );
  }

  public static String printDayOfWeek(int val) {
    return switch (val) {
      case 1 -> "Monday";
      case 2 -> "Tuesday";
      case 3 -> "Wenzday";
      case 4 -> "Thursday";
      case 5 -> "Friday";
      case 6 -> "Saturday";
      case 7 -> "Sunday";
      default -> "Day Not Found";
    };
  }
}
