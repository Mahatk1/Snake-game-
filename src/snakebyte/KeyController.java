package snakebyte;

import java.awt.Font;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/************************************************************************
 * Update this class to complete the snake game.
 * FIXME: update methods to allow use of food, and snake to be animated.
 *        This class uses functional methods for the timer and
 *        creating a new game.
 * CLASS DESCRIPTION
 * This class is the key event controller for the snake game.
 * Holds the keyboard control operations for game.
 ************************************************************************/
public class KeyController implements KeyListener{

    public static final int DELAY = 100;

    public JButton  gameButton;
    public JPanel   lowerPanel;
    private boolean gamePaused;

    private final Food       food;
    private final GamePanel  game;
    private final Snake 	 snake;
    private final Timer 	 timer;

    public KeyController(GamePanel newGame) {
        gameButton  = new JButton("New Game");
        game        = newGame;
        gamePaused  = false;
        lowerPanel  = new JPanel();
        timer 	    = new Timer(DELAY, this::animate);      // sets timer to animate game
        snake       = game.snake;
        food        = game.food;
        timer.start();
        timer.setCoalesce(true);

        gameButton.setFont(new Font("Helvetica", Font.PLAIN, 16));
        gameButton.setMargin(new Insets(20, 20 , 20 , 20));

        gameButton.addActionListener(this::createNewGame);  // listens for signal to create new game
        lowerPanel.add(gameButton);
    }

    private void animate(ActionEvent event) {
        //TODO: use "paint" method from GamePanel

        //TODO: use "checkCollisions" method to check if snake
        //      collides with playing area boundaries

        //TODO: check if game is over and display "game over" graphics
        //      in playing area, otherwise check for food collisions
        //      while snake is moving.

    }

    private void checkCollisions() {
        double xMax = GamePanel.WIDTH - 2 * Snake.SQUARE;
        double yMax = GamePanel.WIDTH - 2 * Snake.SQUARE;

        //TODO: check for snake collisions on game panel borders

        //TODO:check if snake collides with itself.

        //TODO: if game over stop timer
    }

    private void createNewGame(ActionEvent event) {
        SwingUtilities.invokeLater(Viewer::new);
    }

    private void detectKeyPress(int keyCode) {
        //TODO: Use "switch expression" to create the actions for
        //      snake movements UP, DOWN, LEFT, RIGHT, PAUSE
        //      Snake cannot "run over" its body, this will end game.

            //TODO: Use SPACE key to pause snake game!
            //TODO: stop timer if game paused, restart timer after pause.

        //TODO: repaint game
    }

    //TODO: snake starts/points to the LEFT, don't want to reverse back
    //      unto itself, should only move UP, DOWN, RIGHT.
    private void detectStartKey(int keyCode){

        //TODO: repaint game
    }


    public void keyPressed(KeyEvent keyPressEvent) {
        int keyPress = keyPressEvent.getKeyCode();
        //TODO: update key presses for starting game
        //TODO: continuously check for keyboard press signals
    }

    //These key detection responses not used.
    public void keyReleased(KeyEvent keyReleaseEvent) {}
    public void keyTyped(KeyEvent keyTypedEvent) {}
    


}
