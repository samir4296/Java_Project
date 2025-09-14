import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class knowUs extends JFrame implements MouseListener
{
	JPanel p1;
    JLabel l1,l2,l3,l6;
    JButton b1;
	Cursor c1;
	ImageIcon img20;
	ImageIcon back=new ImageIcon(".\\Images\\backButton.png");
	
	public knowUs()
	{
		super("Know about Us");
        this.setSize(540,600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
        
		img20 = new ImageIcon("Foodflow logo.png");
		this.setIconImage(img20.getImage());
		
        c1 = new Cursor(Cursor.HAND_CURSOR);
		
		l6=new JLabel();
		l6.setIcon(back);
		l6.setBounds(20, 30, 33, 33);
		l6.addMouseListener(this);
		this.add(l6);
		
		p1=new JPanel();
        p1.setSize(new Dimension(500,600));
        p1.setBackground(Color.white);
        p1.setLayout(null);
        this.add(p1);
		
		l1=new JLabel();
        l1.setText("Welcome Foodflow");
        l1.setForeground(Color.black);
        l1.setBounds(100,30,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Monotype Corsiva",Font.BOLD,40));
        p1.add(l1);
		
		l1=new JLabel();
        l1.setText("Hi! We have created our project.");
        l1.setForeground(Color.black);
        l1.setBounds(140,60,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Arial",Font.PLAIN,17));
        p1.add(l1);
		
		l1=new JLabel();
        l1.setText("Team Member:");
        l1.setForeground(Color.black);
        l1.setBounds(50,100,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Franklin Gothic Medium",Font.BOLD,30));
        p1.add(l1);
		
		l1=new JLabel();
        l1.setText("O Rokiya Ibne Tanha ");
        l1.setForeground(Color.black);
        l1.setBounds(55,140,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Arial",Font.PLAIN,18));
        p1.add(l1);
		
		l1=new JLabel();
        l1.setText("O Mohammad Samir ");
        l1.setForeground(Color.black);
        l1.setBounds(55,170,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Arial",Font.PLAIN,18));
        p1.add(l1);
		
		l1=new JLabel();
        l1.setText("O Sumaiya Jahan Pushpita");
        l1.setForeground(Color.black);
        l1.setBounds(55,200,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Arial",Font.PLAIN,18));
        p1.add(l1);
		
		l1=new JLabel();
        l1.setText("Why need a  management system?");
        l1.setForeground(Color.red);
        l1.setBounds(50,250,500,30);
        l1.setLayout(null);
        l1.setFont(new Font("Arial",Font.BOLD,20));
        p1.add(l1);
		
		l1=new JLabel();
        l1.setText("- Super easy recipe and menu management.");
        l1.setForeground(Color.black);
        l1.setBounds(50,280,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Arial",Font.PLAIN,20));
        p1.add(l1);
		
		l1=new JLabel();
        l1.setText("- Simplified online ordering.");
        l1.setForeground(Color.black);
        l1.setBounds(50,310,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Arial",Font.PLAIN,20));
        p1.add(l1);
		
		l1=new JLabel();
        l1.setText("- Managing accounts can be much easier.");
        l1.setForeground(Color.black);
        l1.setBounds(50,340,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Arial",Font.PLAIN,20));
        p1.add(l1);
		
		l1=new JLabel();
        l1.setText("- Helps you save costs.");
        l1.setForeground(Color.black);
        l1.setBounds(50,370,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Arial",Font.PLAIN,20));
        p1.add(l1);
		
		l1=new JLabel();
        l1.setText("We will keep updating.Thank you!");
        l1.setForeground(Color.blue);
        l1.setBounds(110,430,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Arial",Font.PLAIN,20));
        p1.add(l1);
		
		
		/*b1 = new MyButton();
		b1.setText("OK");;
		b1.setFocusPainted(false);
		b1.setBounds(160,490,200,30);
		b1.setFont(new Font("Tahoma", Font.BOLD, 20));
		b1.setCursor(c1);
		((MyButton) b1).setRedius(8);
		b1.setBorder(null);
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
        }); */
	}
	public void mouseClicked(MouseEvent e) {
		
		if(e.getSource()==l6) {
			user u=new user();
		    this.setVisible(false);
			u.setVisible(true);
		}
		
	}
	public void mousePressed(MouseEvent e) {
		
	}
	public void mouseReleased(MouseEvent e) {
		
	}
	public void mouseEntered(MouseEvent e) {
		if(e.getSource()==l6) {
			l6.setForeground(Color.BLACK);
		}
		
	}
	public void mouseExited(MouseEvent e) {
		if(e.getSource()==l6) {
			l6.setForeground(Color.WHITE);
		}
		
	}
	
	 /*public void actionPerformed(ActionEvent e) 
	{
        if(e.getSource()==b1) 
	    {
			FoodCover fc=new FoodCover();
		    this.setVisible(false);
			fc.setVisible(true);
			
	 */
	public static void main(String[]args) {
		knowUs k=new knowUs();
		k.show();
	}
}   
