public class DAY4 {
    public static void main(String[] args) {
        //SWITCH AND BREAK
     /*   int day = 4;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
        }
// Outputs "Thursday" (day 4)
        int countdown = 3;

        while (countdown > 0) {
            System.out.println(countdown);
            countdown--;
        }

        System.out.println("Happy New Year!!");
        //DO WHILE LOOP
        int i = 0;
        do {
            System.out.println(i);
            i++;
        }
        while (i < 5);*/

        //BREAK and CONTINUE
        for (int J = 0; J < 6; J++) {
            if (J == 2) {
                continue;
            }
            if (J == 4) {
                break;
            }
            System.out.println(J);


        }
    }
}
