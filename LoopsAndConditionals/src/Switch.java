public class Switch {
    public static void main(String[] args) {

        int switchValue = 4;

        switch (switchValue) {
            case 1:
                System.out.println("Value was 1");
                break;
            case 2:
                System.out.println("Value was 2");
                break;
            case 3: case 4: case 5:
                System.out.println("Value was a 3, 4, or 5");
                System.out.println("It was actually a " + switchValue);
                break;
        
            default:
                System.out.println("No value was found");
                break;
        }

        String month = "OCTOBER";
        System.out.println(getQuarter(month));
    }

    public  static String getQuarter(String month){
        return switch (month){
            case "JANUARY", "FEBRUARY", "MARCH" -> "1st";
            case "APRIL", "MAY", "JUNE" -> "2nd";
            case "JULY", "AUGUST", "SEPTEMBER" -> "3rd";
            case "OCTOBER", "NOVEMBER", "DECEMBER" -> "4th";
            default -> {
                String badResponse = month + " is bad";
                yield badResponse;
            }
        };
    }


}
