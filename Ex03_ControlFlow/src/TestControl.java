public class TestControl {

    public static void main(String[] args) {

        int n = 0;

        while (n < 10) {
            System.out.println("n = " + n + ", n + 10 =" + (n + 10));
            n++;
        }

        int i = 1;
        int result = 1;
        while (i < 10){
            result = result * 2;
            System.out.println("n = " + i + ", 2^n = "  + result);
            //System.out.println("(" + n + ", " + (i + 10) + ")");
            i++;
        }

        for (int m = 0; m < 10; m ++){
            System.out.println("n = " + m + ", n + 10 =" + (m + 10));
        }

        int result2 = 1;
        for (int y = 1; y < 10; y++){
            result2 = result2 * 2;
            System.out.println("n = " + y + ", 2^n = "  + result2);
        }

        int x = 2;

        if (x < 1 || x > 7){
            System.out.println("Incorrect number. Number must be between 1 and 7");
        }
        else if (x <= 5){
            System.out.println("Today is a Weekday");
        }
        else {
            System.out.println("Today is a Weekend");
        }

        switch (x) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Today is a Weekday");
                break;
            case 6:
            case 7:
                System.out.println("Today is a Weekend");
                break;
            default:
                System.out.println("Incorrect number. Number must be between 1 and 7");
        }





    /*int m = 10;
        do {
            System.out.println(m);
            m++;
        } while (m < 20);*/

    }
}
