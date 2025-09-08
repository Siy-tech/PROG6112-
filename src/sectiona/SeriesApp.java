package sectiona;

import java.util.Scanner;

//main class
public class SeriesApp {
    public static void main(String[] args) {
        //heading display
        System.out.println("LATEST SERIES - 2025");
        System.out.println("**********************************************************");

        Scanner input = new Scanner(System.in);
        Series manager = new Series();

        String start;
        // Loop to keep on asking if the user wants to launch menu or exit
        do {
            System.out.print("\nEnter (1) to launch menu or any other key to exit:");
            start = input.nextLine();

            if ("1".equals(start)) {
                manager.showMenu();
            } else {
                System.out.println("Application closed.");
            }
        } while ("1".equals(start));

        //closing scanner
        input.close();
    }

}


/* References

The Independent Institute of Education (IIE) (2025) PROG6112: Lecture Resources and Learning Materials. The IIE, South Africa.
OpenAI (2025) ChatGPT (AI language model). Available at: https://chat.openai.com/ (Accessed: 6 September 2025).

*/


