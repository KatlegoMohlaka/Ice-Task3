package ice.task.pkg3;

import java.util.Scanner;

public class ICETASK3 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Your Name: ");
        String name = input.nextLine();

        System.out.println(" " + name + "");

        input.close();
    }
}