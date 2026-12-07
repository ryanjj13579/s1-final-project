import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class FinalProject extends JPanel implements MouseMotionListener, MouseListener, ActionListener{
    private int highScore;
    private int numStrokes = 0;

        
    //Ball Position and velocity 
    private double ballX = 100;
    private double ballY = 250;
    private int ballRadius = 10;
    private double vx = 0;
    private double vy = 0;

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

    public void paintComponent(Graphics g){
        //Hole
        g.setColor(Color.BLACK);
        g.fillOval(HoleX - HoleRadius, HoleY - HoleRadius , HoleRadius*2, HoleRadius * 2);

        //Ball
        g.setColor(Color.RED);
        g.fillOval((int)(ballX - ballRadius), (int)(ballY - ballRadius), ballRadius * 2, ballRadius * 2);

        //AimLine
        if(isDragging){
            g.setColor(Color.GRAY);
            g.drawLine((int)ballX, (int)ballY, MouseX, MouseY);
        }
        

    }

    public void mouseMoved (MouseEvent event){
        MouseX = event.getX();
        MouseY = event.getY();
        repaint();
        
    }

    public void mousePressed(MouseEvent event){
        // gameTimer.start();
        // while(gameTimer != 0){
        //     repaint();
        // }
        if(vx==0 && vy == 0 && (Math.pow(Math.pow(MouseX-ballX,2)+Math.pow(MouseY-ballY,2),0.5)<=10)){
            isDragging = true;
            MouseX = event.getX();
            MouseY = event.getY();
        }
    }

    public void mousePower(MouseEvent event){
            this.vx = -(MouseX - ballX)*0.07;
            this.vy = -(MouseY - ballY)*0.07;
            
            repaint();
    }


    public void mouseDragged(MouseEvent event ){

        mouseMoved(event);

    }

    public void mouseReleased(MouseEvent event){
        if(isDragging){
            isDragging = false;
            mousePower(event);
            numStrokes++;
            
        }
    }

    public void mouseClicked(MouseEvent event){
        
    }

    public void mouseEntered(MouseEvent event){}

    public void mouseExited(MouseEvent event){}
    public static void main(String[] args) {
        new FinalProject(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ballX += vx;
        ballY += vy;

        vx*= 0.98;
        vy*= 0.98;
        if(Math.abs(vx)<0.05 && Math.abs(vy)<0.05 ){
            vx = 0;
            vy = 0;
    }
    
    while (ballX != HoleX && ballY != HoleY){
        if (Math.abs(ballX - HoleX) <= 50 && Math.abs(ballY - HoleY) <=50){
            vx=0;
            vy=0;
            ballX = HoleX;
            ballY= HoleY;
            System.out.println(numStrokes);
        }
        numStrokes++;
    }
    repaint();
}
}
    
