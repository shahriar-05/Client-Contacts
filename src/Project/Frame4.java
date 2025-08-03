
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
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import javax.swing.JOptionPane;

public class Frame4 extends JFrame{
    private JLabel l1,l2;
    private JTextField t1;
    private JButton b1,b2;
    private ImageIcon icon1;
    private Container c;
    private Font f1,f2;
    private Cursor cur;
    
    Frame4(){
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
        c.setBackground(Color.orange);
        
        l1=new JLabel("SEARCHING FOR A CONTACT");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setBounds(230,1,600,100);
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
        l2.setBackground(Color.cyan);
        l2.setForeground(Color.BLACK);
        l2.setHorizontalAlignment(JLabel.CENTER);
        l2.setFont(f2);
        c.add(l2);
        
        t1=new JTextField();
        t1.setBounds(350,200,300,60);
        t1.setHorizontalAlignment(JTextField.CENTER);
        t1.setFont(f2);
        c.add(t1);
    
    b1=new JButton("SEARCH");
        b1.setBounds(400,300,200,50);
        b1.setFont(f2);
        b1.setBackground(Color.GREEN);
        b1.setForeground(Color.RED);
        b1.setCursor(cur);
        b1.setFont(f2);
        
        b1.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            
            String s1=t1.getText();
            send(s1);
           dispose();
            
            
            Frame2 fr2=new Frame2();
            fr2.setVisible(true);
        }
        });
        c.add(b1);
        
        
        
        
        
        
        b2=new JButton("LOGOUT");
        b2.setBounds(400,350,200,60);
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
    void send(String s){
             try{
                FileReader fr =new FileReader("Contacts.txt");
                BufferedReader br=new BufferedReader(fr);
              while (true) {
                String line = br.readLine();
                if (line == null) {
                    break;
                }
                if (line.length() != 0) {
                    String[] parts = line.split(" ");
                    if(parts[0].equals(s)){
                        JOptionPane.showMessageDialog(null,parts[0]+" "+parts[1]);
                    }
            }
              }
             }catch(IOException e){
                System.out.println(e);
            }
        }
    public static void main(String[] args) {
        Frame4 fr4=new Frame4();
        fr4.setVisible(true);
        
    }
}


