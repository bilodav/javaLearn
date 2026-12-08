public class PhoneticAlphabet {

  public static void main(String[] args) {
    String letter = "A";

    System.out.println(
      "The word for " + letter + " is : " + phoneticWord(letter)
    );
  }

  public static String phoneticWord(String letter) {
    switch (letter) {
      case "A":
        return "Able";
      case "B":
        return "Baker";
      case "C":
        return "Charlie";
      case "D":
        return "Dog";
      case "E":
        return "Echo";
      default:
        return "Letter Not Found";
    }
  }
}
