public class App {
    public static void main(String[] args) {
        int weeknumber = 3;
        String Dayname; 

        switch (weeknumber) {
            case 1:
                Dayname = "Monday";
                break;
            case 2:
                Dayname = "Tuesday";
                break;
            case 3:
                Dayname = "wednesday";
                break;
            case 4:
                Dayname = "Thursday";
                break;
            case 5:
                Dayname = "Friday";
                break;
            default:
                Dayname = "invalid day";
                break;
        }
        System.out.println("valid day was " + Dayname);
    }
}
