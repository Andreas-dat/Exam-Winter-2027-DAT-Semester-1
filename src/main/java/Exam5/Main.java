package Exam5;

public class Main {
    public static void main(String[] args) {
        Quizz quizz = new Quizz();

        Question q1 = new Question("Hvad spiste Andreas til morgenmad?", "Havregrød");
        Question q2 = new Question("Hvad for Andreas i karakter?", "13");
        Question q3 = new Question("Hvad hedder Andreas til efternavn?", "Simonsen");
        Question q4 = new Question("Hvad hedder Andreas forlovede?", "Tanya");
        Question q5 = new Question("Hvad hedder Andreas til mellem navn", "Leth");

        quizz.addQuestion(q1);
        quizz.addQuestion(q2);
        quizz.addQuestion(q3);
        quizz.addQuestion(q4);
        quizz.addQuestion(q5);

        quizz.start();


    }

}
