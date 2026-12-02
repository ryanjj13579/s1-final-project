import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class FinalProject extends JPanel implements MouseMotionListener {
    private int highScore;
    private int numStrokes = 0;

        
    //Ball Position and velocity 
    private double ballX = 100;
    private double ballY = 250;
    private int ballRadius = 10;
    private double vx = 0;
    private double vy = 0

    //Draging and Aiming
    private boolean isDragging = false;
    private int dragX;
    private int dragY;

    //Hole Position
    private int HoleX = 650;
    private int HoleY = 250;
    private int HoleRadius = 16;
    
    //Mouse tracking numbers
    private int MouseX = 100;
    private int MouseY = 250;
    private int prevMouseX = 100;
    private int prevMouseY = 250;
    private double mouseSpeed = 0;
    private Timer gameTimer;
    
    public FinalProject(int Highscore){
        this.highScore = Highscore;
        this.numStrokes = 0;

        JFrame myFrame = new JFrame();
        myFrame.setSize(1000,1000);
        myFrame.add(this);
        myFrame.setVisible(true);

        addMouseListener(this);
        addMouseMotionListener(this);

        gameTimer = new Timer(16, this);
        gameTimer.start();
    
    }
    
    public void Movement()

    public void paintComponent(Graphics g){
        ballX += vx;
        ballY += vy;
        //Hole
        g.setColor(Color.BLACK);
        g.fillOval(HoleX - HoleRadius, HoleY - HoleRadius , HoleRadius, HoleRadius * 2);

        //Ball
        g.setColor(Color.RED);
        g.fillOval((int)(ballX - ballRadius), (int)(ballY - ballRadius), ballRadius * 2, ballRadius * 2);

        //AimLine
        if(isDragging){
            
        }

    }

    public void mouseMoved (MouseEvent event){
        if (vx == 0 && vy == 0){

        }
        MouseX = event.getX();
        MouseY = event.getY();
        repaint();
    }

    
}
