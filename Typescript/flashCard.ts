
export class flashCard {
    private Question: string;
    private correctAnswer: string;
    private isAnswerCorrect: boolean;

    constructor(Question: string, correctAnswer: string) {
        this.Question = Question;
        this.correctAnswer = correctAnswer;
        this.isAnswerCorrect = false;
    }


    public getQuestion(): string {
        return this.Question;
    }
    public getcorrectAnswer(): string {
        return this.correctAnswer;
    }

    public check(answer: string) {
        if (this.correctAnswer.toLowerCase() === answer.toLowerCase()) {
            return this.isAnswerCorrect = true;
        } else {
            return this.isAnswerCorrect = false;
        }

    }

    public getisAnswerCorrect(): boolean {
        return this.isAnswerCorrect;
    }
}
