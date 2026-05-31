import java.awt.*;
import java.awt.event.*;
public class KEFrame extends Frame implements KeyListener{
    public KEFrame()
    {
        setTitle("Key Event demo");
        addKeyListener(this);
    }
    public void KeyPressed(KeyEvent ke)
    {
        setBackground(Color.blue);
    }
     public void KeyReleased(KeyEvent ke)
    {
        setBackground(Color.yellow);
    }
     public void KeyTyped(KeyEvent ke)
    {
        setBackground(Color.red);
    }
    public static void main(String args[])
    {
        KEFrame kf=new KEFrame();
        kf.setSize(300,300);
        kf.setVisible(true);
    }
}