import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FoodCover extends JFrame implements ActionListener,MouseListener
{
	    JLabel l,l1,l2,l3,l4,l5,l6; 
		JPanel p1,p2;
		Cursor c1;
		ImageIcon img0,img20;
		
	public FoodCover()
		{
		super("Foodflow");
	    this.setSize(1920,1080);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLayout(null);
		this.getContentPane().setBackground(new Color(0,0,0));
		
		c1 = new Cursor(Cursor.HAND_CURSOR);	
		
		img0 = new ImageIcon(".\\Images\\Welcome Foodflow.gif");
		l = new JLabel(img0);
	    l.setBounds(175,40,1152,648);
	    this.add(l);
		
		p1 = new JPanel();
	    p1.setSize(new Dimension(1920,1080));
	    p1.setBackground(Color.black);
	    p1.setLayout(null);
		this.add(p1);

		img20 = new ImageIcon(".\\Images\\Foodflow logo.png");
		this.setIconImage(img20.getImage());
		
	    l1 = new JLabel("Owner");
	    l1.setFont(new Font("Times New Roman",Font.BOLD,20));
	    l1.setForeground(Color.white);
		l1.setBackground(Color.black);
		l1.setFocusable(false);
		l1.setCursor(c1);
	    l1.setBounds(550,7,100,20);
		l1.addMouseListener(this);
	    p1.add(l1);
		
		/*l3 = new JLabel("Know about us");
		l3.setFont(new Font("Times New Roman",Font.BOLD,20));
		l3.setForeground(Color.white);
		l3.setBackground(Color.black);
		l3.setFocusable(false);
		l3.setCursor(c1);
		l3.setBounds(30,7,150,20);
		l3.addMouseListener(this);
		p1.add(l3);*/
 
		l4 = new JLabel("Sign In");
		l4.setFont(new Font("Times New Roman",Font.BOLD,20));
		l4.setForeground(Color.white);
		l4.setBackground(Color.black);
		l4.setFocusable(false);
		l4.setCursor(c1);
		l4.setBounds(650,7,90,20);
		//l4.addActionListener(this);
		l4.addMouseListener(this);
		p1.add(l4);

		l5 = new JLabel("Sign up");
		l5.setFont(new Font("Times New Roman",Font.BOLD,20));
		l5.setForeground(Color.white);
		l5.setBackground(Color.black);
		l5.setFocusable(false);
		l5.setCursor(c1);
		l5.setBounds(750,7,90,20);
		//l5.addActionListener(this);
		l5.addMouseListener(this);
		p1.add(l5);

		
		this.setVisible(true);

		}
		
		public void actionPerformed(ActionEvent e)
		{
		
	    }
	    public void mouseClicked(MouseEvent e) {
		
		if(e.getSource()==l4) {
			this.setVisible(false);
			SignIn s=new SignIn();
			s.setVisible(true);
		}
		if(e.getSource()==l5) {
			this.setVisible(false);
			SignUp su=new SignUp();
			su.setVisible(true);
		}
		if(e.getSource()==l1) {
			this.setVisible(false);
			Owner o1=new Owner();
			o1.setVisible(true);
		}
		
		/*if(e.getSource()==l3) {
			this.setVisible(false);
			knowUs k=new knowUs();
			k.setVisible(true);
		}*/
        		
	}
	public void mousePressed(MouseEvent e) {
		
	}
	public void mouseReleased(MouseEvent e) {
		
	}
	public void mouseEntered(MouseEvent e) {
		
		/*if(e.getSource()==l2) {
			l2.setForeground(new Color(112,112,112));
		}*/
		
		if(e.getSource()==l4) {
			l4.setForeground(Color.WHITE);
		}
		if(e.getSource()==l5) {
			l5.setForeground(Color.WHITE);
		}
		if(e.getSource()==l1) {
			l1.setForeground(Color.WHITE);
		}
		/*if(e.getSource()==l3) {
			l3.setForeground(Color.WHITE);
		}*/
	}
	public void mouseExited(MouseEvent e) {
		
		/*if(e.getSource()==l2) {
			l2.setForeground(new Color(112,112,112));
		}
		if(e.getSource()==l3) {
			l3.setForeground(new Color(112,112,112));
		}*/
		
		if(e.getSource()==l4) {
			l4.setForeground(new Color(112,112,112));
		}
		if(e.getSource()==l5) {
			l5.setForeground(new Color(112,112,112));
		}
		if(e.getSource()==l1) {
			l1.setForeground(new Color(112,112,112));
		}
		
	}
	public static void main(String[]args) {
		FoodCover form=new FoodCover();
		form.show();
	}	
}
