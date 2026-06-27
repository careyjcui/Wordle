import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Wordle extends Application{

    private ArrayList<String> input = new ArrayList<>();
    private Rectangle[][] letterSquares = new Rectangle[6][5];
    private Text[][] letters = new Text[6][5];
    private String[] words = new String[2283];
    private String word = "";
    private int guesses = 0;
    private boolean gameOver = false;
    private Text text = new Text("");
    private Button button = new Button("Play Again");
    private VBox gameOverElements = new VBox(10);
    private VBox keyboard = new VBox(10);
    private HashMap<String, StackPane> keys = new HashMap<>();
    private HashMap<String, Rectangle> keyboardSquares = new HashMap<>();

    /**
     * Runs the game
     * Initializes game variables, sets up game elements, and takes user input
     * 
     * @param stage a Stage to display the Scene on
     */
    @Override
    public void start(Stage stage) throws IOException {

        //read from list of words
        BufferedReader br = new BufferedReader(new FileReader("src/main/resources/WordList.txt"));
        //fill in array of words
        for (int i = 0; i < 2283; i++) {
            words[i] = br.readLine();
        }
        //generate random word
        word = words[(int) (2283 * Math.random())];
        System.out.println(word); //cheating
        //create root node
        VBox vBox = new VBox(10);
        vBox.setAlignment(Pos.CENTER);

        //create title display and add to root node
        Text title = new Text("Wordle");
        title.setFont(Font.font("Arial", 60));
        vBox.getChildren().addAll(title, new Text(""));

        //set up 6 rows of letter slots
        for (int i = 0; i < 6; i++) {
            HBox hBox = new HBox(10);
            hBox.setAlignment(Pos.CENTER);
            //set up 5 letter slots in each row
            for (int j = 0; j < 5; j++) {
                StackPane stackPane = new StackPane();
                Rectangle base = new Rectangle(56, 56, Paint.valueOf("black"));
                letterSquares[i][j] = new Rectangle(50, 50, Paint.valueOf("white"));
                letters[i][j] = new Text();
                letters[i][j].setFont(Font.font("Arial", FontWeight.BLACK, 30));
                stackPane.getChildren().addAll(base, letterSquares[i][j], letters[i][j]);
                hBox.getChildren().add(stackPane);
            }
            vBox.getChildren().add(hBox);
        }

        //customize restart button
        button.setFont(Font.font("Arial", 30));
        button.setOnAction(this::buttonClick);

        //format game over text
        text.setFont(Font.font("Arial", 30));
        //add text and button with some spacing to the game over elements layout
        gameOverElements.getChildren().addAll(text, new Text(""), button);
        gameOverElements.setAlignment(Pos.CENTER);
        gameOverElements.setVisible(false);

        //create visual keyboard
        keyboard.setAlignment(Pos.CENTER);
        //create stackpanes for each letter
        keyboardSquares.put("q", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("w", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("e", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("r", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("t", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("y", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("u", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("i", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("o", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("p", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("a", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("s", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("d", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("f", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("g", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("h", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("j", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("k", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("l", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("z", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("x", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("c", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("v", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("b", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("n", new Rectangle(40, 40, Paint.valueOf("white")));
        keyboardSquares.put("m", new Rectangle(40, 40, Paint.valueOf("white")));
        //add a box and text to each stackpane
        for (String letter: keyboardSquares.keySet()) {
            keys.put(letter, new StackPane());
            Rectangle base = new Rectangle(44, 44, Paint.valueOf("black"));
            Text text = new Text(letter.toUpperCase());
            text.setFont(Font.font("Arial", 24));
            keys.get(letter).getChildren().addAll(base, keyboardSquares.get(letter), text);
        }
        //create 3 rows of keys
        HBox topRow = new HBox(5);
        topRow.setAlignment(Pos.CENTER);
        HBox middleRow = new HBox(5);
        middleRow.setAlignment(Pos.CENTER);
        HBox bottomRow = new HBox(5);
        bottomRow.setAlignment(Pos.CENTER);
        //add stackpanes to each row
        topRow.getChildren().addAll(keys.get("q"), keys.get("w"), keys.get("e"), keys.get("r"), keys.get("t"), keys.get("y"), keys.get("u"), keys.get("i"), keys.get("o"), keys.get("p"));
        middleRow.getChildren().addAll(keys.get("a"), keys.get("s"), keys.get("d"), keys.get("f"), keys.get("g"), keys.get("h"), keys.get("j"), keys.get("k"), keys.get("l"));
        bottomRow.getChildren().addAll(keys.get("z"), keys.get("x"), keys.get("c"), keys.get("v"), keys.get("b"), keys.get("n"), keys.get("m"));
        //add each row of keys to the keyboard
        keyboard.getChildren().addAll(topRow, middleRow, bottomRow);

        //add game over elements and keyboard to the controls stackpane, and add the controls to the root node
        StackPane controls = new StackPane();
        controls.getChildren().addAll(gameOverElements, keyboard);
        vBox.getChildren().addAll(new Text(""), controls);

        //create scene
        Scene scene = new Scene(vBox, 600, 800);

        //detect letter typed
        scene.setOnKeyTyped(event -> {
            //make sure the input string has at least 1 char
            if (event.getCharacter().length() >= 0) {
                char c = event.getCharacter().charAt(0);
                //check if the user typed a letter and they have not already typed 5 letters and the game is not over
                if (Character.isLetter(c) && input.size() < 5 && !gameOver) {
                    input.add(Character.toString(c).toLowerCase());
                    //display the typed letter
                    letters[guesses][input.size() - 1].setText(input.get(input.size() - 1).toUpperCase());
                    //turn letters red if user entered an invalid word
                    if (input.size() == 5 && !containsWord(input, words)) {
                        for (Text letter: letters[guesses]) {
                            letter.setFill(Paint.valueOf("red"));
                        }
                    }
                }
            }
        });

        //detect backspace and enter keys pressed
        scene.setOnKeyPressed(event -> {
            //detect backspace pressed
            if (event.getCode().equals(KeyCode.BACK_SPACE)) {
                //delete last letter if there are letters
                if (!input.isEmpty()) {
                    input.remove(input.size() - 1);
                    //remove the deleted letter from display
                    letters[guesses][input.size()].setText("");
                    //turn letters black if there were 5 letters before deletion
                    if (input.size() == 4) {
                        for (Text letter: letters[guesses]) {
                            letter.setFill(Paint.valueOf("black"));
                        }
                    }
                }
            }
            //detect enter pressed
            if (event.getCode().equals(KeyCode.ENTER)) {
                //submit guess if there are 5 letters and the word is valid
                if (input.size() == 5 && containsWord(input, words)) {
                    //change square color
                    for (int i = 0; i < 5; i++) {
                        //correct spot
                        if (input.get(i).equals(word.substring(i, i + 1))) {
                            letterSquares[guesses][i].setFill(Paint.valueOf("green"));
                            keyboardSquares.get(input.get(i)).setFill(Paint.valueOf("green"));
                        }
                        //wrong spot
                        else if (containsLetter(input.get(i), word)) {
                            letterSquares[guesses][i].setFill(Paint.valueOf("yellow"));
                            if (!keyboardSquares.get(input.get(i)).getFill().equals(Paint.valueOf("green"))) keyboardSquares.get(input.get(i)).setFill(Paint.valueOf("yellow"));
                        }
                        //wrong letter
                        else {
                            letterSquares[guesses][i].setFill(Paint.valueOf("grey"));
                            if (keyboardSquares.get(input.get(i)).getFill().equals(Paint.valueOf("white"))) keyboardSquares.get(input.get(i)).setFill(Paint.valueOf("grey"));
                        }
                    }
                    guesses++;
                    //convert the user's guess into a string
                    String guess = "";
                    for (String letter: input) {
                        guess += letter;
                    }
                    //win
                    if (guess.equals(word)) {
                        gameOver = true;
                        text.setText("Congratulations, you win!");
                        gameOverElements.setVisible(true);
                        keyboard.setVisible(false);
                    }
                    //lose
                    else if (guesses >= 6) {
                        gameOver = true;
                        text.setText("The word was " + word.toUpperCase());
                        gameOverElements.setVisible(true);
                        keyboard.setVisible(false);
                    }
                    input.clear();
                }
            }
        });

        //display scene
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Resets game variables, hides the game over elements, and shows the keyboard when the restart button is clicked
     * 
     * @param event an ActionEvent generated by clicking the restart button
     */
    private void buttonClick(ActionEvent event) {
        //reset word
        int random = (int) (2283 * Math.random());
        word = words[random];
        //reset square color and letters
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 5; j++) {
                letterSquares[i][j].setFill(Paint.valueOf("white"));
                letters[i][j].setText("");
            }
        }
        //reset keyboard color
        for (String letter: keyboardSquares.keySet()) {
            keyboardSquares.get(letter).setFill(Paint.valueOf("white"));
        }
        //reset other game variables
        guesses = 0;
        gameOver = false;
        //hide play again button and game over text
        gameOverElements.setVisible(false);
        //show keyboard
        keyboard.setVisible(true);
    }

    /**
     * Returns whether or not the specified letter is present in the specified word
     * 
     * @param letter a String containing the letter to search for
     * @param word a String in which the letter will be searched
     * @return true if the letter is in the word, false otherwise
     */
    private boolean containsLetter(String letter, String word) {
        for (int i = 0; i < word.length(); i++) {
            if (word.substring(i, i + 1).equals(letter)) return true;
        }
        return false;
    }

    /**
     * Returns whether or not the specified input word is present in the specified array of words
     * 
     * @param input an ArrayList containing each letter of the input word
     * @param words a String array in which the input word will be searched
     * @return true if the input word is in the array, false otherwise
     */
    private boolean containsWord(ArrayList<String> input, String[] words) {
        String guess = "";
        for (String c: input) {
            guess += c;
        }
        for (String word: words) {
            if (guess.toLowerCase().equals(word)) return true;
        }
        return false;
    }

    /**
     * Calls the launch method to start the game
     * 
     * @param args a String array of arguments
     */
    public static void main(String[] args) {
        launch();
    }
}
