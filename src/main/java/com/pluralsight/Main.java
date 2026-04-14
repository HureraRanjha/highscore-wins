package com.pluralsight;
import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Please enter a game score: ");
        String inputScore = myScanner.nextLine();

        String[] splitMessage = inputScore.split("\\|");
        String[] splitTeam = splitMessage[0].split(":");
        String[] splitScore = splitMessage[1].split(":");
        if (Integer.parseInt(splitScore[0]) > Integer.parseInt(splitScore[1]))
        {
            System.out.println("Winner: " + splitTeam[0]);
        } else if (Integer.parseInt(splitScore[0]) == Integer.parseInt(splitScore[1]))
        {
            System.out.println("Tie!");
        }
        else
        {
            System.out.println("Winner: " + splitTeam[1]);
        }

    }
}
