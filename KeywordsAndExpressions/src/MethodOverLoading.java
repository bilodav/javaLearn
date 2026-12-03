public class MethodOverLoading {
    public static void main(String[] args) {
        int newScore = calculateScore("Tim", 500);
        System.out.println("New score is " + newScore);

        int unNamedScore = calculateScore(75);
        System.out.println("New Score is " + unNamedScore);

        int noParamScore = calculateScore();
        System.out.println(noParamScore + " points ..........");
    }

    public static int calculateScore(String playerName, int score) {
        System.out.println("Player " + playerName + " scored " + score +" points");
        return  score * 1000;
    }

    public static int calculateScore(int score) {
        return  calculateScore("anonymous", 75);
    }


    public static int calculateScore() {
        System.out.println("Unamed player name, no player score");
        return  (0);
    }


}
