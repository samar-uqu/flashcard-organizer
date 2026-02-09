
import type CardOrganizer = require("./CardOrganizer");
import { flashCard } from "./flashCard";

export class newRecentMistakesFirstSorter implements CardOrganizer.CardOrganizer {



    stableSort(cards: flashCard[]): flashCard[] {
        let correct: flashCard[] = [];
        let Incorrect: flashCard[] = [];

        for (const card of cards) {
            if (card.getisAnswerCorrect()) {
                correct.push(card);
            } else {
                Incorrect.push(card);
            }
        }

        return Incorrect.concat(correct);
    }


}