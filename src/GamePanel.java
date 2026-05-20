import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

public class GamePanel extends JPanel
{
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        // Set background to black
        setBackground(Color.BLACK);

        // Paddle variables
        int paddleWidth = 100;
        int paddleHeight = 15;
        int paddleX = (800 - paddleWidth) / 2;
        int paddleY = 500;

        // Draw paddle as white filled rectangle
        g.setColor(Color.WHITE);
        g.fillRect(paddleX, paddleY, paddleWidth, paddleHeight);

        // Ball variables
        int ballDiameter = 20;
        int ballX = (800 - ballDiameter) / 2;
        int ballY = 300;

        // Draw ball as white filled oval
        g.setColor(Color.WHITE);
        g.fillOval(ballX, ballY, ballDiameter, ballDiameter);
    }
}