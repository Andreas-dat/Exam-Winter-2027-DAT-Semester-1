package Exam3;

import java.io.*;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class HighScoreFile {
    private String filePath;
    private ArrayList<Score> scores;

    public HighScoreFile(String filePath) {
        this.filePath = filePath;
        scores = new ArrayList<>();
    }

    private ArrayList<String> readData() throws NoSuchElementException {
        ArrayList<String> data = new ArrayList<>();
        Scanner scan;
        File file = new File(filePath);
        try {
            scan = new Scanner(file);
            scan.nextLine(); //Skip the header :)

            while (scan.hasNextLine()) {
                data.add(scan.nextLine());
            }

        } catch (FileNotFoundException e) {
            System.out.println("We could not find the file");
            return null;
        }
        return data;
    }

    public void load() throws NumberFormatException {
        ArrayList<String> data = readData();
        for (String s : data) {
            String[] splitted = s.split(",");
            String name = splitted[0];
            int score = Integer.parseInt(splitted[1].trim());
            scores.add(new Score(name, score));
        }
    }

    public void addScore(String name, int points) {
        scores.add(new Score(name, points));
    }

    public void save() {
        FileWriter writer;
        File file = new File(filePath);
        try {
            writer = new FileWriter(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try {
            writer.write("Name, Points\n");
            for (Score s : scores) {
                writer.write(s.getName() + "," + s.getPoints() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public Score getBest() {
        Score maxScore = scores.get(0);
        for (int i = 1; i < scores.size(); i++) {
            if (scores.get(i).getPoints() > maxScore.getPoints()) {
                maxScore = scores.get(i);
            }
        }
        return maxScore;
    }


    public ArrayList<Score> getScores() {
        return scores;
    }
}
