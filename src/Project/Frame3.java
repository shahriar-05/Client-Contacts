
package Project;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import javax.swing.JOptionPane;

public class Frame3 extends JFrame {
    private JLabel l1,l2,l3;
    private JTextField t1,t2;
    private JButton b1,b2;
    private ImageIcon icon1;
    private Container c;
    private Font f1,f2;
    private Cursor cur;
    
    Frame3(){
        components();
    }
    public void components(){
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        cur=new Cursor(Cursor.HAND_CURSOR);
        setBounds(300,70,1000,600);
        setTitle("Client Information");
        icon1=new ImageIcon(getClass().getResource("CC1.PNG"));
        setIconImage(icon1.getImage());
        c=this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.ORANGE);
        
        l1=new JLabel("ADDING NEW CONTACT");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setBounds(300,1,400,100);
        f1=new Font("Comic Sans MS",Font.BOLD,30);
        f2=new Font("Arial",Font.BOLD,20);
        l1.setFont(f1);
        l1.setOpaque(true);
        l1.setBackground(Color.BLUE);
        l1.setForeground(Color.WHITE);
        c.add(l1);
        
        l2=new JLabel("Name");
        l2.setBounds(200,200,100,60);
        l2.setFont(f2);
        l2.setOpaque(true);
        l2.setBackground(Color.LIGHT_GRAY);
        l2.setForeground(Color.BLACK);
        l2.setHorizontalAlignment(JLabel.CENTER);
        l2.setFont(f2);
        c.add(l2);
        
        t1=new JTextField();
        t1.setBounds(350,200,300,60);
        t1.setHorizontalAlignment(JTextField.CENTER);
        t1.setFont(f2);
        c.add(t1);
        
        
        l3=new JLabel("Phone");
        l3.setBounds(200,300,100,60);
        l3.setFont(f2);
        l3.setOpaque(true);
        l3.setBackground(Color.LIGHT_GRAY);
        l3.setForeground(Color.BLACK);
        
        l3.setHorizontalAlignment(JLabel.CENTER);
        l3.setFont(f2);
        c.add(l3);
        
        t2=new JTextField();
        t2.setBounds(350,300,300,60);
        t2.setHorizontalAlignment(JTextField.CENTER);
        t2.setFont(f2);
        c.add(t2);
        
        b1=new JButton("ADD");
        b1.setBounds(450,400,100,50);
        b1.setFont(f2);
        b1.setBackground(Color.GREEN);
        b1.setForeground(Color.RED);
        b1.setCursor(cur);
        b1.setFont(f2);
        
        b1.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            dispose();
            String s1=t1.getText();
            String s2=t2.getText();
            String s=s1+" "+s2;
            send(s);
            Frame2 fr2=new Frame2();
            fr2.setVisible(true);
        }
        });
        c.add(b1);
        
        
        
        
        
        //Logout
        b2=new JButton("LOGOUT");
        b2.setBounds(400,460,200,60);
        b2.setFont(f2);
        b2.setBackground(Color.GREEN);
        b2.setForeground(Color.RED);
        
        b2.setCursor(cur);
        b2.setFont(f2);
        
        b2.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            dispose();
            Frame1 fr1=new Frame1();
            fr1.setVisible(true);
        }
        });
        c.add(b2);
    }
    void send(String s) {
        try {
            FileWriter fw = new FileWriter("Contacts.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(s + "\n");
            bw.close();
            JOptionPane.showMessageDialog(null, "Added Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        Frame3 fr3 = new Frame3();
        fr3.setVisible(true);
    }
}
