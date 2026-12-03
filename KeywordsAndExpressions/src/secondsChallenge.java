public class secondsChallenge {
    public static void main(String[] args) {
        getDurationString(-500);
        getDurationString(-500, 5);
        getDurationString(500, 599);


    }

    public static void getDurationString(int seconds){
        if( seconds < 0){
            System.out.println("You entered " + seconds + " seconds , please enter a number above 0" );
            return;
        }
        int totalMinutes = seconds / 60;
        int totalSeconds = seconds % 60;

        getDurationString(totalMinutes, totalSeconds);

    }
        public static void getDurationString(int minutes, int seconds){
            if( minutes < 0){
                System.out.println("You entered " + minutes + " minutes , please enter a number above 0" );
                return;
            }
            if( seconds < 0 || seconds > 59){
                System.out.println("You entered " + seconds + " seconds , please enter a number above or equal to 0 and below 60" );
                return;
            }

            int totalHours = minutes / 60;
            int totalMinutes = minutes % 60;
            System.out.println(totalHours+"h "+ totalMinutes+"m " + seconds+"s ");
    }
}
