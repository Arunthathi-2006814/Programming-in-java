abstract class Question {

    String questionText;
    final int marks;

    Question(String questionText, int marks) {
        this.questionText = questionText;
        this.marks = marks;
    }

    abstract void evaluateAnswer(String answer);

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + marks);
    }
}


class MCQ extends Question {

    String correctAnswer;

    MCQ(String questionText, int marks, String correctAnswer) {
        super(questionText, marks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    void evaluateAnswer(String answer) {

        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println("Correct Answer!");
            System.out.println("Marks Obtained: " + marks);
        } else {
            System.out.println("Wrong Answer!");
            System.out.println("Marks Obtained: 0");
        }
    }

    @Override
    void displayQuestion() {
        super.displayQuestion();
        System.out.println("Question Type: Multiple Choice");
    }
}


class Descriptive extends Question {

    Descriptive(String questionText, int marks) {
        super(questionText, marks);
    }

    @Override
    void evaluateAnswer(String answer) {

        if (answer.length() > 50) {
            System.out.println("Good Descriptive Answer!");
            System.out.println("Marks Obtained: " + marks);
        } else {
            System.out.println("Incomplete Answer!");
            System.out.println("Marks Obtained: " + (marks / 2));
        }
    }

    @Override
    void displayQuestion() {
        super.displayQuestion();
        System.out.println("Question Type: Descriptive");
    }
}


public class Abstract3 {

    public static void main(String[] args) {

        MCQ q1 = new MCQ(
            "What is the capital of India?", 5, "Delhi"
        );

        Descriptive q2 = new Descriptive(
            "Explain Object-Oriented Programming.", 10
        );

        System.out.println("----- MCQ QUESTION -----");

        q1.displayQuestion();

        q1.evaluateAnswer("Delhi");

        System.out.println();

        System.out.println("----- DESCRIPTIVE QUESTION -----");

        q2.displayQuestion();

        q2.evaluateAnswer(
            "Object-oriented programming is a programming paradigm based on objects and classes."
        );
    }
}