
package Project;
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

public class Frame1 extends JFrame{
    private ImageIcon icon1;
    private Container c;
    private JLabel l1,l2,l3;
    private Font f1,f2;
    private JTextField t1;
    private JPasswordField p;
    private JButton b;
    private Cursor cur;
    
    Frame1(){
        components();
    }
    public void components(){
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(300,70,1000,650);
        setTitle("Client Information");
        icon1=new ImageIcon(getClass().getResource("CC1.PNG"));
        setIconImage(icon1.getImage());
        c=this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.CYAN);
        
        l1=new JLabel("CLIENT CONTACTS");
        l1.setBounds(300,1,400,100);
        c.add(l1);
        f1=new Font("Comic Sans MS",Font.BOLD,30);
        l1.setFont(f1);
        f2=new Font("Arial",Font.BOLD,20);
        l2=new JLabel("Username: ");
        l2.setBounds(150,150,150,60);
        l2.setFont(f2);
        c.add(l2);
        l3=new JLabel("Password: ");
        l3.setBounds(150,300,150,60);
        l3.setFont(f2);
        c.add(l3);
        l1.setOpaque(true);
        l1.setBackground(Color.PINK);
        l2.setOpaque(true);
        l2.setBackground(Color.YELLOW);
        l3.setOpaque(true);
        l3.setBackground(Color.YELLOW);
        l1.setHorizontalAlignment(JLabel.CENTER);
        l2.setHorizontalAlignment(JLabel.CENTER);
        l3.setHorizontalAlignment(JLabel.CENTER);
        
        t1=new JTextField();
        t1.setBounds(350,150,300,60);
        t1.setHorizontalAlignment(JTextField.CENTER);
        t1.setFont(f2);
        c.add(t1);
        p=new JPasswordField();
        p.setBounds(350,300,300,60);
        p.setHorizontalAlignment(JTextField.CENTER);
        p.setEchoChar('*');
        p.setFont(f2);
        c.add(p);
        
        b=new JButton("LOGIN");
        b.setBounds(400,450,150,40);
        b.setFont(f2);
        b.setBackground(Color.RED);
        b.setForeground(Color.WHITE);
        cur=new Cursor(Cursor.HAND_CURSOR);
        b.setCursor(cur);
        b.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            if(t1.getText().equals("Shahriar") && p.getText().equals("011223")){
                dispose();
                
                Frame2 fr2=new  Frame2();
                fr2.setVisible(true);
            }
            else{
                JOptionPane.showMessageDialog(null,"INVALID USERNAME OR PASSWORD","LOGIN FAILED",JOptionPane.ERROR_MESSAGE);
            }
        }
        });
        c.add(b);
        
    }
    
    public static void main(String[] args) {
        Frame1 fr1=new Frame1();
        fr1.setVisible(true);
                
    }
}
