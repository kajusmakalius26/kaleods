public class main {

    public static boolean isLeap(int year) {
        if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {
            return true;
        }
        else return false;
    }

    public static int dayOfYear(int day, int month, int year) {

        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (isLeap(year)) {
            daysInMonth[1] = 29;
        }

        if (month < 1 || month > 12) {
            return -1;
        }




        month--; // make it zero indexed
        int counter = daysInMonth[month] - day; // pasiskaiciuojam sio menesio dienas
        month++;

        if (month == 12 && day < 25) {
            return counter - 6;
        }

        if (month == 12 && day == 25) {
            return 0;
        }

        while (month != 11) {

            if (month == 12) {
                month = 0;
            }

            counter += daysInMonth[month];
            month++;

        }
        counter += 25;
        return counter;
    }


    public static void main(String[] args) {
        System.out.println(dayOfYear(1, 1, 2028));
    }
}
