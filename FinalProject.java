import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FinalProject {
    private int highScore;
    private int numStrokes;

    //Ball Position and velocity 
    private double ballX = 100;
    private double ballY = 250;
    
    

    public FinalProject(int Highscore){
        this.Highscore = Highscore;
        this.numStrokes = numStrokes;
        timer  = new Timer(16, this);
    }

    public void Ball(Graphics g){
        super.paintComponent(g);
        g.drawOval(0, -50, 20, 20);
        g.setColor(Color.RED);
        g.fillOval(0,-50,20,20);
        
    }

    // public int coordinates(int x, int y){
    //     return 
    // }
}
