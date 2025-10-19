/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vu.physicsassignment;
import java.util.Scanner;
/**
 *
 * @author Administrator
 */
public class Physicsassignment {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of members: ");
        int members = input.nextInt();

        for (int i = 1; i <= members; i++) {
            System.out.println("\n--- Member " + i + " ---");

            System.out.print("Enter principal amount: ");
            double principal = input.nextDouble();

            System.out.print("Enter number of years: ");
            int years = input.nextInt();

            double interestRate = 0.05; // 5%
            double investmentValue = principal * Math.pow(1 + interestRate, years);

            System.out.println("Investment value after " + years + " years = " + investmentValue);
        }

        input.close();
    }
}

