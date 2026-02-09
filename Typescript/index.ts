
import { flashCard } from "./flashCard";
import { newRecentMistakesFirstSorter } from "./newRecentMistakesFirstSorter";

let myCard: flashCard[] = [

    new flashCard("The keyboard is an output device?", "False"),
    new flashCard("The CPU is the brain of the computer?", "True"),
    new flashCard("RAM is a type of temporary memory?", "True"),
    new flashCard("Software is the physical part of the computer?", "False"),
    new flashCard("Hardware means the physical components of a computer?", "True"),
    new flashCard("Wi-Fi is a type of wireless connection?", "True")
]

// ---------Test Answer---------

myCard[0]!.check("false"); // correct
myCard[1]!.check("true"); // correct
myCard[2]!.check("false"); // wrong
myCard[3]!.check("false"); // correct
myCard[4]!.check("false"); // wrong
myCard[5]!.check("true"); // correct

let order = new newRecentMistakesFirstSorter();
let orderList = order.stableSort(myCard);

console.log("\n----The Sorted List----");
for (const card of orderList) {
    console.log(card.getQuestion());

}

