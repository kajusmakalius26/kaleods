import java.util.Scanner;

public class TripCostCalculator {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int n = input();
        double t = getTransport();
        boolean b = getLunch();
        double one = oneStudent(t, b);
        double tot = total(n, one);

        output(n, t, b, one, tot);
    }

    public static int input() {
        int n = 0;
        while (n <= 0) {
            System.out.print("Enter number of students: ");
            n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Invalid number of students");
            }
        }
        return n;
    }

    public static double getTransport() {
        double t = -1;
        while (t < 0) {
            System.out.print("Enter transport cost per student: ");
            t = sc.nextDouble();
            if (t < 0) {
                System.out.println("Invalid transport cost");
            }
        }
        return t;
    }

    public static boolean getLunch() {
        System.out.print("Will the group have lunch (yes or no)? ");
        String ans = sc.next();
        while (true) {
            if (ans.equalsIgnoreCase("yes")) {
                return true;
            }
            else if (ans.equalsIgnoreCase("no")) {
                return false;
            }
            else {
                System.out.println("Write yes or no");
                ans = sc.next();
            }
        }
    }

    public static double oneStudent(double t, boolean b) {
        double sum = 12 + t;
        if (b == true) {
            sum = sum + 7;
        }
        return sum;
    }

    public static double total(int n, double one) {
        double tot = n * one;
        return tot;
    }

    public static void output(int n, double t, boolean b, double one, double tot) {
        double l = 0;
        if (b == true) {
            l = 7;
        }

        System.out.println("\n");
        System.out.println("Students: " + n);
        System.out.println("Admission: " + 12.0);
        System.out.println("Transport: " + t);
        System.out.println("Lunch: " + l);
        System.out.println("One-student cost: " + one);
        System.out.println("Group cost: " +  tot);
    }
}