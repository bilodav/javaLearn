public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello Bilo");

        boolean isAlien = false;
        if(isAlien == false){
            System.out.println("bilo is not alien");
            System.out.println("And I am scared of Aliens");
        }

        int topScore = 80;
        if (topScore < 100){
            System.out.println("You got the highscore!");
        }

        int secondTopScore = 81;
        if (topScore > secondTopScore && topScore < 100) {
            System.out.println("Greater than second top score and less than 100");
        }

        if((topScore > 90) || (secondTopScore <= 90)){
            System.out.println("Either or both of the conditions are true");
        }

        int newValue = 50;
        if(newValue == 50){
            System.out.println("This is an error");
        }

        boolean  isCar = false;
        if (!isCar){
            System.out.println("This is not supposed to happen ");
        }

        String makeOFCar = "Volkswagen";
        boolean isDomestic = makeOFCar == "Volkswagen" ? false : true;

        System.out.println(isDomestic + " Result");

        double num1 = 20.00;
        double num2 = 80.00;

        double calced = (num1 + num2) * 100.00;
        double remain = calced % 40.00;

        boolean isZero = remain == 0.00 ? true : false;
        if(!isZero){
            System.out.println("Got some remainder");
        }
    }
}
