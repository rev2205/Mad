package com.example.aiinterviewbuddy;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.*;

public class MainActivity extends AppCompatActivity {

    private int score = 0;
    private int totalAttempted = 0;


    private TextView questionText, resultText;
    private RadioGroup optionsGroup;
    private RadioButton optionA, optionB, optionC, optionD;
    private Button submitButton, nextButton, endButton;


    private List<Question> questions;
    private int currentIndex = 0;
    private String correctAnswer = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        questionText = findViewById(R.id.questionText);
        resultText = findViewById(R.id.resultText);
        optionsGroup = findViewById(R.id.optionsGroup);
        optionA = findViewById(R.id.optionA);
        optionB = findViewById(R.id.optionB);
        optionC = findViewById(R.id.optionC);
        optionD = findViewById(R.id.optionD);
        submitButton = findViewById(R.id.submitButton);
        nextButton = findViewById(R.id.nextButton);

        loadStaticQuestions();
        showQuestion(currentIndex);

        submitButton.setOnClickListener(v -> {
            int selectedId = optionsGroup.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selected = findViewById(selectedId);

            String answer = selected.getText().toString().substring(3); // removes "A. ", "B. ", etc.


            if (answer.equals(correctAnswer)) {
                resultText.setText("✅ Correct!");
                score++;
            } else {
                resultText.setText("❌ Incorrect! Correct Answer: " + correctAnswer);
            }
            totalAttempted++;

            nextButton.setEnabled(true);
        });

        nextButton.setOnClickListener(v -> {
            currentIndex++;
            if (currentIndex < questions.size()) {
                showQuestion(currentIndex);
                resultText.setText("");
                optionsGroup.clearCheck();
                nextButton.setEnabled(false);
            } else {
                questionText.setText("\uD83C\uDF89 Quiz Finished!");
                optionA.setVisibility(View.GONE);
                optionB.setVisibility(View.GONE);
                optionC.setVisibility(View.GONE);
                optionD.setVisibility(View.GONE);
                submitButton.setEnabled(false);
                nextButton.setEnabled(false);
            }
        });

        endButton = findViewById(R.id.endButton);

        endButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("score", score);
            intent.putExtra("attempted", totalAttempted);
            startActivity(intent);
            finish(); // Optional: Close MainActivity
        });
    }




    private void loadStaticQuestions() {
        questions = new ArrayList<>();
        questions.add(new Question(
                "Which of the following is not a feature of OOP in Java?",
                new String[]{"Encapsulation", "Polymorphism", "Platform Independence", "Inheritance"},
                "Platform Independence"
        ));
        questions.add(new Question(
                "What does the 'static' keyword mean in Java?",
                new String[]{"It makes a variable constant", "It belongs to the class, not an object", "It can’t be accessed", "It is a final variable"},
                "It belongs to the class, not an object"
        ));
        questions.add(new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[]{"implements", "inherits", "extends", "instanceof"},
                "extends"
        ));
        questions.add(new Question(
                "Which of these is not a Java keyword?",
                new String[]{"static", "Boolean", "void", "private"},
                "Boolean"
        ));

        questions.add(new Question(
                "Which of the following is a superclass of every class in Java?",
                new String[]{"Object", "Class", "Main", "Constructor"},
                "Object"
        ));

        questions.add(new Question(
                "Which operator is used by Java run-time implementations to free memory?",
                new String[]{"delete", "free", "None", "remove"},
                "None"
        ));

        questions.add(new Question(
                "Which of the following is not a Java feature?",
                new String[]{"Object-oriented", "Use of pointers", "Portable", "Dynamic"},
                "Use of pointers"
        ));

        questions.add(new Question(
                "Java source code is compiled into:",
                new String[]{"Bytecode", "Machine code", "Assembly code", "None"},
                "Bytecode"
        ));

        questions.add(new Question(
                "Which of these cannot be used for a variable name in Java?",
                new String[]{"identifier", "keyword", "string", "number"},
                "keyword"
        ));

        questions.add(new Question(
                "Which package contains the Random class?",
                new String[]{"java.util", "java.lang", "java.io", "java.math"},
                "java.util"
        ));

        questions.add(new Question(
                "Which method is used to compare two strings in Java?",
                new String[]{"==", "equals()", "compare()", "compareTo()"},
                "equals()"
        ));

        questions.add(new Question(
                "What is the size of a byte variable in Java?",
                new String[]{"8-bit", "16-bit", "32-bit", "64-bit"},
                "8-bit"
        ));

        questions.add(new Question(
                "What is the default value of a reference variable in Java?",
                new String[]{"null", "0", "false", "undefined"},
                "null"
        ));

        questions.add(new Question(
                "Which of these is used to handle exceptions?",
                new String[]{"try-catch", "if-else", "for loop", "switch"},
                "try-catch"
        ));

        questions.add(new Question(
                "Which keyword is used to define a constant in Java?",
                new String[]{"const", "final", "static", "define"},
                "final"
        ));

        questions.add(new Question(
                "Which of these classes are part of java.util package?",
                new String[]{"ArrayList", "Scanner", "HashMap", "All of the above"},
                "All of the above"
        ));

        questions.add(new Question(
                "What does JVM stand for?",
                new String[]{"Java Variable Machine", "Java Virtual Machine", "Java Verified Machine", "None"},
                "Java Virtual Machine"
        ));

        questions.add(new Question(
                "Which method is called when an object is created?",
                new String[]{"constructor", "main", "finalize", "init"},
                "constructor"
        ));

        questions.add(new Question(
                "Which of the following loops will always execute at least once?",
                new String[]{"for", "while", "do-while", "None"},
                "do-while"
        ));

        questions.add(new Question(
                "Java supports:",
                new String[]{"Multiple inheritance through classes", "Multilevel inheritance", "Multiple inheritance through interfaces", "Both B and C"},
                "Both B and C"
        ));

        questions.add(new Question(
                "Which keyword is used to prevent inheritance in Java?",
                new String[]{"final", "static", "abstract", "sealed"},
                "final"
        ));

        questions.add(new Question(
                "Which class is used to take input from the user?",
                new String[]{"Scanner", "InputReader", "BufferedReader", "DataReader"},
                "Scanner"
        ));

        questions.add(new Question(
                "Which exception is thrown when an array is accessed with an illegal index?",
                new String[]{"IndexOutOfBoundsException", "NullPointerException", "ArrayIndexException", "ArithmeticException"},
                "IndexOutOfBoundsException"
        ));

        questions.add(new Question(
                "What is the return type of the hashCode() method in Object class?",
                new String[]{"int", "long", "boolean", "float"},
                "int"
        ));

        questions.add(new Question(
                "Which collection does not allow duplicates?",
                new String[]{"List", "Set", "Map", "Queue"},
                "Set"
        ));

        questions.add(new Question(
                "What is the output of 10 + 20 + \"Java\"?",
                new String[]{"30Java", "Java30", "1020Java", "Java1020"},
                "30Java"
        ));

        questions.add(new Question(
                "Which interface must be implemented for a class to be runnable?",
                new String[]{"Runnable", "Threadable", "Run", "Executor"},
                "Runnable"
        ));

        questions.add(new Question(
                "Which of the following is used to implement abstraction?",
                new String[]{"Interface", "Abstract class", "Both", "None"},
                "Both"
        ));

        questions.add(new Question(
                "What is the default value of an int variable?",
                new String[]{"0", "null", "undefined", "NaN"},
                "0"
        ));

        questions.add(new Question(
                "Which class is the parent class of all exceptions?",
                new String[]{"Throwable", "Error", "Exception", "RuntimeException"},
                "Throwable"
        ));

        questions.add(new Question(
                "Which method is used to get the length of a string?",
                new String[]{"length()", "size()", "getLength()", "count()"},
                "length()"
        ));

        questions.add(new Question(
                "Which access modifier makes a member accessible only within its own class?",
                new String[]{"private", "protected", "public", "default"},
                "private"
        ));

        questions.add(new Question(
                "What is the use of 'this' keyword?",
                new String[]{"Refers to current object", "Refers to parent class", "Refers to static method", "None"},
                "Refers to current object"
        ));

        questions.add(new Question(
                "What does the 'break' statement do?",
                new String[]{"Exits the loop", "Skips to next iteration", "Ends program", "None"},
                "Exits the loop"
        ));

        questions.add(new Question(
                "What does the 'continue' statement do?",
                new String[]{"Skips current iteration", "Ends loop", "Restarts loop", "None"},
                "Skips current iteration"
        ));

        questions.add(new Question(
                "What is the superclass of all arrays in Java?",
                new String[]{"Object", "Array", "Collection", "ArrayObject"},
                "Object"
        ));

        questions.add(new Question(
                "What type of language is Java?",
                new String[]{"Procedural", "Functional", "Object-oriented", "None"},
                "Object-oriented"
        ));

        questions.add(new Question(
                "Which of the following is not a primitive type?",
                new String[]{"int", "float", "String", "boolean"},
                "String"
        ));

        questions.add(new Question(
                "Which keyword is used to implement an interface?",
                new String[]{"implements", "extends", "inherits", "interface"},
                "implements"
        ));

        questions.add(new Question(
                "Which method is used to convert string to lowercase?",
                new String[]{"toLowerCase()", "lower()", "toSmall()", "small()"},
                "toLowerCase()"
        ));

        questions.add(new Question(
                "How many types of constructors are there in Java?",
                new String[]{"1", "2", "3", "4"},
                "2"
        ));

        questions.add(new Question(
                "Which operator is used to concatenate strings in Java?",
                new String[]{"+", "&", "*", "#"},
                "+"
        ));

        questions.add(new Question(
                "What is an interface in Java?",
                new String[]{"A blueprint of a class", "A concrete class", "An enum", "None"},
                "A blueprint of a class"
        ));

        questions.add(new Question(
                "Which of the following can be declared abstract?",
                new String[]{"Class", "Method", "Both", "None"},
                "Both"
        ));

        questions.add(new Question(
                "Which of these is a checked exception?",
                new String[]{"IOException", "NullPointerException", "ArrayIndexOutOfBoundsException", "ArithmeticException"},
                "IOException"
        ));

        questions.add(new Question(
                "Which keyword is used to define a method that will not change in child classes?",
                new String[]{"final", "static", "const", "super"},
                "final"
        ));

        questions.add(new Question(
                "What is used to allocate memory dynamically in Java?",
                new String[]{"new", "malloc", "alloc", "create"},
                "new"
        ));

    }

    private void showQuestion(int index) {
        Question q = questions.get(index);
        String questionTitle = "Q" + (index + 1) + ": " + q.getQuestion();
        questionText.setText(questionTitle);
        String[] opts = q.getOptions();
        optionA.setText("A. " + opts[0]);
        optionB.setText("B. " + opts[1]);
        optionC.setText("C. " + opts[2]);
        optionD.setText("D. " + opts[3]);
        correctAnswer = q.getCorrectAnswer();
    }

    static class Question {
        private final String question;
        private final String[] options;
        private final String correctAnswer;

        public Question(String question, String[] options, String correctAnswer) {
            this.question = question;
            this.options = options;
            this.correctAnswer = correctAnswer;
        }

        public String getQuestion() { return question; }
        public String[] getOptions() { return options; }
        public String getCorrectAnswer() { return correctAnswer; }
    }
}
