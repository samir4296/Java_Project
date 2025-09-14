import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class feedback extends JFrame implements ActionListener
{
	JPanel p1;
    JLabel l1,l2,l3;
	JTextArea a;
    JButton b1,b2;
	JScrollPane sc;
	Cursor c1;
	ImageIcon img20;
	
	public feedback()
	{
		super("Feedback");
        this.setSize(550,450);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
       
	   img20 = new ImageIcon(".\\Images\\Foodflow logo.png");
		this.setIconImage(img20.getImage());
		
        c1 = new Cursor(Cursor.HAND_CURSOR);
		
		p1=new JPanel();
        p1.setSize(new Dimension(600,400));
        p1.setBackground(Color.white);
        p1.setLayout(null);
        this.add(p1);
		
		l1=new JLabel();
        l1.setText("You may give us a feedback:");
        l1.setForeground(Color.black);
        l1.setBounds(50,20,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Franklin Gothic Medium",Font.PLAIN,18));
        p1.add(l1);
		
		a = new JTextArea();
		a.setFont(new Font("Arial",Font.PLAIN,18));
		a.setBackground(new Color(234,248,255));
        a.setForeground(Color.black);
		a.setLineWrap(true);
		a.setWrapStyleWord(true);
	
		sc = new JScrollPane(a);
		sc.setBounds(50,60,450,280);
		p1.add(sc);
		
		b1 = new MyButton();
		b1.setText("Back");
		b1.setFocusPainted(false);
		b1.setBounds(50,350,100,30);
		b1.setFont(new Font("Tahoma", Font.BOLD, 20));
		b1.setCursor(c1);
		((MyButton) b1).setRedius(8);
		b1.setBorder(null);;
		p1.add(b1);
		b1.addActionListener(this);
		b1.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b1.setBackground(new Color(0,105,150));
                b1.setForeground(new Color(255, 255, 255));
            }
            public void mouseExited(MouseEvent e) {
                b1.setForeground(new Color(0,105,150));
                b1.setBackground(new Color(255, 255, 255));
            }
        });
			
		b2 = new MyButton();
		b2.setText("Submit");;
		b2.setFocusPainted(false);
		b2.setBounds(400,350,100,30);
		b2.setFont(new Font("Tahoma", Font.BOLD, 20));
		b2.setCursor(c1);
		((MyButton) b2).setRedius(8);
		b2.setBorder(null);
		p1.add(b2);
		b2.addActionListener(this);
		b2.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b2.setBackground(new Color(0,105,150));
                b2.setForeground(new Color(255, 255, 255));
            }
            public void mouseExited(MouseEvent e) {
                b2.setForeground(new Color(0,105,150));
                b2.setBackground(new Color(255, 255, 255));
            }
        }); 
	}
	
	 public void actionPerformed(ActionEvent e) 
	{
        if(e.getSource()==b1) 
	    {
			user u=new user();
		    this.setVisible(false);
			u.setVisible(true);
			
	    }
        else if(e.getSource()==b2)	
		{
			JOptionPane.showMessageDialog(null,"You have successfully submitted.","Massage box",1);
		}			
    }
	public static void main(String[]args) {
		feedback form=new feedback();
		form.show();
	}
}   
