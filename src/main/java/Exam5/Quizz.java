package Exam5;

import java.util.ArrayList;
import java.util.Collections;

public class Quizz {
   private ArrayList<Question> questions;
   private int score;
   private final int START_SCORE = 0;

   public Quizz() {
       questions = new ArrayList<>();
   }

   public void addQuestion(Question question) {
       questions.add(question);
   }

   public void start() {
       boolean play = true;
       while (play) {
           Collections.shuffle(questions);
           for(Question q : questions) {
               if(q.isCorrect(TextUI.promptText(q.getText()))) {
                   score++;
               }
           }
           TextUI.dissplayMesage("You got " + score + "/" + questions.size() + " correct");

          if(!TextUI.promptBinary("Do you wanna play again Y/n"))  {
              TextUI.dissplayMesage("Okay bye bye :)");
              play = false;
          }
          score = START_SCORE;
       }
   }
}
