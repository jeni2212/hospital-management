package prj;

import java.util.Scanner;
public class rsp1 {


	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String[] choices = {"Rock", "Paper", "Scissor"};

	        System.out.println("Rock Paper Scissor Game - 2 Players");

	        for (int i = 1; i <= 3; i++) {
	            System.out.println("\nRound " + i);

	            System.out.println("Player 1: Choose 0 for Rock, 1 for Paper, 2 for Scissor");
	            int p1 = sc.nextInt();

	            System.out.println("Player 2: Choose 0 for Rock, 1 for Paper, 2 for Scissor");
	            int p2 = sc.nextInt();

	            System.out.println("Player 1 chose: " + choices[p1]);
	            System.out.println("Player 2 chose: " + choices[p2]);
	            String result = (p1 == p2) ? "It's a Tie!" :
	                    ((p1 == 0 && p2 == 2) || (p1 == 1 && p2 == 0) || (p1 == 2 && p2 == 1))
	                    ? "Player 1 Wins!" : "Player 2 Wins!";

	            System.out.println("Result: " + result);
	        }

	        System.out.println("\nGame Over! Thanks for playing!");
	        sc.close();
	    }
	

}
