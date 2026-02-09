import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<flashCard> myCards = new ArrayList<>();
        myCards.add(new flashCard("The keyboard is an output device?", "False"));
        myCards.add(new flashCard("The CPU is the brain of the computer?", "True"));
        myCards.add(new flashCard("RAM is a type of temporary memory?", "True"));
        myCards.add(new flashCard("Software is the physical part of the computer?", "False"));
        myCards.add(new flashCard("Hardware means the physical components of a computer?", "True"));
        myCards.add(new flashCard("Wi-Fi is a type of wireless connection?", "True"));

        System.out.println(" ------- Start! ------- ");

        for (flashCard card : myCards) {
            System.out.println(card.getQuestion());
            System.out.println("Write Your Answer: ");
            String answer = scanner.nextLine();
            card.check(answer);
            if (card.getisAnswerCorrect()) {
                System.out.println("Your Answer is Correct!\n");
            } else {
                System.out.println("Your Answer is Wrong!, try again\n");
            }

        }
        RecentMistakesFirstSorter order = new RecentMistakesFirstSorter();
        List<flashCard> orderList = order.stableSort(myCards);

        System.out.println("The Sorted List: ");
        for (flashCard c : orderList) {

            System.out.println(c.getQuestion());
        }

    }
}
