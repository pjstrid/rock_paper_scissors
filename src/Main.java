import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();

        int playerScore = 0;
        int computerScore = 0;

        System.out.println();
        System.out.println("Hej och välkommen till spelet: sten, sax, påse!");
        System.out.println("REGLER:");
        System.out.println("Du möter Datorn");
        System.out.println("Först till 3 poäng vinner spelet");



        while (playerScore < 3 && computerScore < 3) {
            System.out.println("------------------------------------------------");
            System.out.println("Vad väljer du?");
            String playerChoice = in.nextLine();

            System.out.println("Du valde: " + playerChoice);
            String computerChoice = "";

            int computerRandom = random.nextInt(1, 4);
            if (computerRandom == 1) {
                computerChoice = "sten";
                System.out.println("Datorn valde: " + computerChoice);
                System.out.println();
            } else if (computerRandom == 2) {
                computerChoice = "sax";
                System.out.println("Datorn valde: " + computerChoice);
                System.out.println();
            } else if (computerRandom == 3) {
                computerChoice = "påse";
                System.out.println("Datorn valde: " + computerChoice);
                System.out.println();
            }

            if (computerChoice.equals("sten") && playerChoice.equals("sax")) {
                computerScore++;
                System.out.println("Datorn vann omgången...");
                System.out.println();
                System.out.println("Ställning");
                System.out.println("Du: " + playerScore);
                System.out.println("Datorn: " + computerScore);
            } else if (computerChoice.equals("sten") && playerChoice.equals("påse")) {
                playerScore++;
                System.out.println("Du vann omgången!");
                System.out.println();
                System.out.println("Ställning");
                System.out.println("Du: " + playerScore);
                System.out.println("Datorn: " + computerScore);
            } else if (computerChoice.equals("sten") && playerChoice.equals("sten")) {
                System.out.println("Oavgjord omgång.");
                System.out.println();
                System.out.println("Ställning");
                System.out.println("Du: " + playerScore);
                System.out.println("Datorn: " + computerScore);
            } else if (computerChoice.equals("påse") && playerChoice.equals("sten")) {
                computerScore++;
                System.out.println("Datorn vann omgången...");
                System.out.println();
                System.out.println("Ställning");
                System.out.println("Du: " + playerScore);
                System.out.println("Datorn: " + computerScore);
            } else if (computerChoice.equals("påse") && playerChoice.equals("sax")) {
                playerScore++;
                System.out.println("Du vann omgången!");
                System.out.println();
                System.out.println("Ställning");
                System.out.println("Du: " + playerScore);
                System.out.println("Datorn: " + computerScore);
            } else if (computerChoice.equals("påse") && playerChoice.equals("påse")) {
                System.out.println("Oavgjord omgång.");
                System.out.println();
                System.out.println("Ställning");
                System.out.println("Du: " + playerScore);
                System.out.println("Datorn: " + computerScore);
            } else if (computerChoice.equals("sax") && playerChoice.equals("påse")) {
                computerScore++;
                System.out.println("Datorn vann omgången...");
                System.out.println();
                System.out.println("Ställning");
                System.out.println("Du: " + playerScore);
                System.out.println("Datorn: " + computerScore);
            } else if (computerChoice.equals("sax") && playerChoice.equals("sten")) {
                playerScore++;
                System.out.println("Du vann omgången!");
                System.out.println();
                System.out.println("Ställning");
                System.out.println("Du: " + playerScore);
                System.out.println("Datorn: " + computerScore);
            } else if (computerChoice.equals("sax") && playerChoice.equals("sax")) {
                System.out.println("Oavgjord omgång.");
                System.out.println();
                System.out.println("Ställning");
                System.out.println("Du: " + playerScore);
                System.out.println("Datorn: " + computerScore);
            }

        }
        if (playerScore == 3) {
            System.out.println();
            System.out.println("------------------------------------------------");
            System.out.println("DU VANN SPELET!!!");
            System.out.println("------------------------------------------------");
        } else {
            System.out.println("------------------------------------------------");
            System.out.println("Datorn vann spelet..");
            System.out.println("------------------------------------------------");

        }
    }
}