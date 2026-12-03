public class MethodChallenge {
    public static void main(String[] args) {

        String name = "Bilo";
        int score = 1000;
        int position = calculateHighScorePosition(score);

        displayHighScorePosition(name, position);
    }
    public static void displayHighScorePosition(String name, int position) {
        System.out.println(name + " managed to get into position " + position + " on the high score list");
    }

    public static int calculateHighScorePosition(int score) {
        int position = 4;
        if(score >= 1000){
            position =  1;
        } else if ( score >= 500 && score < 1000){
            position = 2;
        } else if (score >= 100 && score < 500){
            position = 3;
        } 
        return position;
    }
}
