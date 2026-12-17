package Exam5;

import java.util.ArrayList;

public class Question {
    private String text;
    private String answer;

    public Question(String text, String answer) {
        this.text = text;
        this.answer = answer;
    }

    public boolean isCorrect(String answer) {
        return this.answer.equalsIgnoreCase(answer);
    }

    public String getText() {
        return text;
    }

    public String getAnswer() {
        return answer;
    }
}
