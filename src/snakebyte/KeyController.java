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
 * CLASS DESCRIPTION
 * This class is the key event controller for the snake game.
 * Holds the keyboard control operations for game.
 ************************************************************************/
public class KeyController implements KeyListener{

    public static final int DELAY = 100;

    public JButton  gameButton;
    public JPanel   lowerPanel;
    private boolean gamePaused;

    private  final Food       food;
    private final GamePanel   game;
    private  final Snake 	  snake;
    private final Timer 	  timer;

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
        if(gamePaused)
            return;

        snake.move();
        food.checkSnakeCollision();
        checkCollisions();

        if(snake.hasSelfCollision()){
            game.isOver = true;
            game.repaint();
            timer.stop();
            return;
        }

        if (Math.abs(snake.getX() - food.getX()) < Snake.SQUARE &&
                Math.abs(snake.getY() - food.getY()) < Snake.SQUARE) {
            snake.grow();
            food.setLocation();
        }

        game.repaint();

    }

    private void checkCollisions() {
        double xMax = GamePanel.WIDTH - 2 * Snake.SQUARE;
        double yMax = GamePanel.HEIGHT - 2 * Snake.SQUARE;
        double snakeX = snake.getX();
        double snakeY = snake.getY();

        if (snakeX < 0 || snakeX > xMax || snakeY < 0 || snakeY > yMax) {
            System.out.println("Game Over: Snake hit the wall! (x=" + snakeX + ", y=" + snakeY + ")");
            game.isOver = true;
            timer.stop();
        }



    }

    private void createNewGame(ActionEvent event) {
        SwingUtilities.invokeLater(Viewer::new);
    }

    private void detectKeyPress(int keyCode) {
        if (gamePaused && keyCode != KeyEvent.VK_SPACE) return;

        switch (keyCode) {
            case KeyEvent.VK_UP -> {
                                        if (snake.direction != Direction.DOWN){
                                            snake.direction = Direction.UP;
                                        }
                                    }

            case KeyEvent.VK_DOWN-> {
                                            if (snake.direction != Direction.UP) {
                                                snake.direction = Direction.DOWN;
                                            }
                                     }

            case KeyEvent.VK_LEFT-> {

                                        if (snake.direction != Direction.RIGHT) {
                                            snake.direction = Direction.LEFT;
                                        }
                                    }

            case KeyEvent.VK_RIGHT-> {

                                        if (snake.direction != Direction.LEFT){
                                            snake.direction = Direction.RIGHT;
                                        }
                                    }

            case KeyEvent.VK_SPACE-> {
                                        gamePaused = !gamePaused;

                                        if (gamePaused) {
                                            timer.stop();
                                            System.out.println("Game Paused.");
                                        } else {
                                            timer.start();
                                            System.out.println("Game Resumed.");
                                        }
                                    }
        }

        game.repaint();
    }

    private void detectStartKey(int keyCode){

        //TODO: repaint game
        if (snake.isMoving) return;
        if (keyCode == KeyEvent.VK_UP || keyCode == KeyEvent.VK_DOWN || keyCode == KeyEvent.VK_RIGHT) {
            snake.isMoving = true;
            detectKeyPress(keyCode);
        }
        game.repaint();
    }


    public void keyPressed(KeyEvent keyPressEvent) {
        int keyPress = keyPressEvent.getKeyCode();
        if (!snake.isMoving) {
            detectStartKey(keyPress);
        } else {
            detectKeyPress(keyPress);
        }
    }

    //These key detection responses not used.
    public void keyReleased(KeyEvent keyReleaseEvent) {}
    public void keyTyped(KeyEvent keyTypedEvent) {}



}
