public class flashCard {
    private String Question;
    private String correctAnswer;
    private boolean isAnswerCorrect;

    public flashCard(String Question, String correctAnswer) {
        this.correctAnswer = correctAnswer;
        this.Question = Question;
        this.isAnswerCorrect = false;
    }

    public String getcorrectAnswer() {
        return correctAnswer;
    }

    public String getQuestion() {
        return Question;
    }

    public void check(String answer) {

        if (this.correctAnswer.equalsIgnoreCase(answer)) {
            this.isAnswerCorrect = true;
        } else {
            this.isAnswerCorrect = false;

        }
    }

    public boolean getisAnswerCorrect() {
        return this.isAnswerCorrect;
    }
}
