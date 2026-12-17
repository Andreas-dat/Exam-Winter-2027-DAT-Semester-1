package Exam3;

import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {

        HighScoreFile highScoreFile = new HighScoreFile("doc/Scores");

        try {
            highScoreFile.load();
        }catch (NoSuchElementException e ) {
        }

        for(Score s : highScoreFile.getScores()) {
            System.out.println(s);
        }

        highScoreFile.addScore("Tanya", 800);
        Score best = highScoreFile.getBest();
        System.out.println(best);
        highScoreFile.save();


    }
}
