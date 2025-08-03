
package Project;
import javax.swing.JFrame;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
import java.awt.Container;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import java.awt.Cursor;

public class Frame2 extends JFrame{
    private ImageIcon icon1;
    private Container c;
    private JLabel l1;
    private Font f1,f2;
    private JButton b1,b2,b3,b4;
    private Cursor cur;
    
    Frame2(){
        components();
    }
    public void components(){
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(300,70,1000,600);
        setTitle("Client Information");
        icon1=new ImageIcon(getClass().getResource("CC1.PNG"));
        setIconImage(icon1.getImage());
        c=this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.PINK);
        
        l1=new JLabel("OPTIONS");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setBounds(300,1,400,100);
        f1=new Font("Comic Sans MS",Font.BOLD,30);
        f2=new Font("Arial",Font.BOLD,20);
        l1.setFont(f1);
        l1.setOpaque(true);
        l1.setBackground(Color.BLUE);
        l1.setForeground(Color.WHITE);
        c.add(l1);
        
        b1=new JButton("ADD");
        b1.setBounds(100,200,200,60);
        b1.setFont(f2);
        b1.setBackground(Color.YELLOW);
        b1.setForeground(Color.BLACK);
        cur=new Cursor(Cursor.HAND_CURSOR);
        b1.setCursor(cur);
        b1.setFont(f2);
        
        b1.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            dispose();
            Frame3 fr3=new Frame3();
            fr3.setVisible(true);
        }
        });
        c.add(b1);
        
        b2=new JButton("SEARCH");
        b2.setBounds(400,200,200,60);
        b2.setFont(f2);
        b2.setBackground(Color.YELLOW);
        b2.setForeground(Color.BLACK);
        cur=new Cursor(Cursor.HAND_CURSOR);
        b2.setCursor(cur);
        b2.setFont(f2);
        
        b2.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            dispose();
            Frame4 fr4=new Frame4();
            fr4.setVisible(true);
        }
        });
        c.add(b2);
        
        b3=new JButton("DELETE");
        b3.setBounds(700,200,200,60);
        b3.setFont(f2);
        b3.setBackground(Color.YELLOW);
        b3.setForeground(Color.BLACK);
        cur=new Cursor(Cursor.HAND_CURSOR);
        b3.setCursor(cur);
        b3.setFont(f2);
        
        b3.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            dispose();
            Frame5 fr5=new Frame5();
            fr5.setVisible(true);
        }
        });
        c.add(b3);
        
        b4=new JButton("LOGOUT");
        b4.setBounds(400,350,200,60);
        b4.setFont(f2);
        b4.setBackground(Color.GREEN);
        b4.setForeground(Color.RED);
        cur=new Cursor(Cursor.HAND_CURSOR);
        b4.setCursor(cur);
        b4.setFont(f2);
        
        b4.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            dispose();
            Frame1 fr1=new Frame1();
            fr1.setVisible(true);
        }
        });
        c.add(b4);
}
    
    
    
    
    public static void main(String[] args) {
        Frame2 fr2=new Frame2();
        fr2.setVisible(true);
                
    }
}