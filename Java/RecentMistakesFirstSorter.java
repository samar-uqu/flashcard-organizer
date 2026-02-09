import java.util.List;
import java.util.ArrayList;

public class RecentMistakesFirstSorter implements CardOrganizer {

    @Override
    public List<flashCard> stableSort(List<flashCard> cards) {

        List<flashCard> correct = new ArrayList<>();
        List<flashCard> Incorrect = new ArrayList<>();

        for (flashCard card : cards) {
            if (card.getisAnswerCorrect()) {
                correct.add(card);
            } else {
                Incorrect.add(card);

            }
        }
        Incorrect.addAll(correct);
        return Incorrect;

    }

}
