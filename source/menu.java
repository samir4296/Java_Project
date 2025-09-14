import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class menu extends JFrame implements MouseListener
{
	JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l11,l12,l13,l14,l15,l16,l17,l18,l19,l20,l21,l22,l23,l24,l25,l26,l27,l28,l30;
	JPanel p1,p2,p3;
	JButton b1;
	Cursor c;
	ImageIcon img20;
	ImageIcon back=new ImageIcon(".\\Images\\back1.png");
	
	public menu()
	{
		
		this.setTitle("Show Menu");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(1920,1080);
		this.getContentPane().setBackground(new Color(28,28,28));
		this.setLayout(null);
		
		img20 = new ImageIcon("Foodflow logo.png");
		this.setIconImage(img20.getImage());
		
		l1=new JLabel();
		l1.setText("Welcome  to  our  Restaurant");
		l1.setFont(new Font("Monotype Corsiva",Font.BOLD,60));
		l1.setForeground(Color.white);
		l1.setBounds(350,10,2000,100);
		this.add(l1);
        
		l30=new JLabel();
		l30.setIcon(back);
		l30.setBounds(40, 30, 40, 40);
		l30.addMouseListener(this);
		this.add(l30);
		
		p1=new JPanel();
		p1.setBounds(30,140,400,500);
		p1.setBackground(new Color(140,140,140));
		p1.setLayout(null);
		this.add(p1);

		p2=new JPanel();
		p2.setBounds(480,140,400,500);
		p2.setBackground(new Color(140,140,140));
		p2.setLayout(null);
		this.add(p2);

		p3=new JPanel();
		p3.setBounds(930,140,400,500);
		p3.setBackground(new Color(140,140,140));
		p3.setLayout(null);
		this.add(p3);

		l2=new JLabel();
		l2.setText("Main Dish");
		l2.setBounds(120,24,400,40);
		l2.setForeground(Color.black);
		l2.setFont(new Font("Ink Free",Font.BOLD,35));
		p1.add(l2);

		l3=new JLabel();
		l3.setText("Fast Food");
		l3.setBounds(120,24,400,40);
		l3.setForeground(Color.black);
		l3.setFont(new Font("Ink Free",Font.BOLD,35));
		p2.add(l3);

		l4=new JLabel();
		l4.setText("Drinks");
		l4.setBounds(140,24,400,40);
		l4.setForeground(Color.black);
		l4.setFont(new Font("Ink Free",Font.BOLD,35));
		p3.add(l4);

		l4=new JLabel();
		l4.setText("Classic Burger..........................120tk/-");
		l4.setBounds(20,90,400,40);
		l4.setForeground(Color.black);
		l4.setFont(new Font("Ink Free",Font.BOLD,20));
		p2.add(l4);

		l5=new JLabel();
		l5.setText("Chicken Cheese Burger...............180/-");
		l5.setBounds(20,130,400,40);
		l5.setForeground(Color.black);
		l5.setFont(new Font("Ink Free",Font.BOLD,20));
		p2.add(l5);

		l6=new JLabel();
		l6.setText("Bbq Garlic Cheese Burger...........160/-");
		l6.setBounds(20,170,400,40);
		l6.setForeground(Color.black);
		l6.setFont(new Font("Ink Free",Font.BOLD,20));
		p2.add(l6);

		l7=new JLabel();
		l7.setText("French Fry..................................125/-");
		l7.setBounds(20,210,400,40);
		l7.setForeground(Color.black);
		l7.setFont(new Font("Ink Free",Font.BOLD,20));
		p2.add(l7);

		l8=new JLabel();
		l8.setText("Wonton 6 Pcs................................110/-");
		l8.setBounds(20,250,400,40);
		l8.setForeground(Color.black);
		l8.setFont(new Font("Ink Free",Font.BOLD,20));
		p2.add(l8);

		l9=new JLabel();
		l9.setText("Spicy Nachos...............................150/-");
		l9.setBounds(20,290,400,40);
		l9.setForeground(Color.black);
		l9.setFont(new Font("Ink Free",Font.BOLD,20));
		p2.add(l9);

		l11=new JLabel();
		l11.setText("Chicken Chatbox...........................150/-");
		l11.setBounds(20,330,400,40);
		l11.setForeground(Color.black);
		l11.setFont(new Font("Ink Free",Font.BOLD,20));
		p2.add(l11);

		l12=new JLabel();
		l12.setText("Main Dish 1...................................100/-");
		l12.setBounds(20,90,400,40);
		l12.setForeground(Color.black);
		l12.setFont(new Font("Ink Free",Font.BOLD,20));
		p1.add(l12);

		l13=new JLabel();
		l13.setText("Main Dish 2...................................100/-");
		l13.setBounds(20,130,400,40);
		l13.setForeground(Color.black);
		l13.setFont(new Font("Ink Free",Font.BOLD,20));
		p1.add(l13);

		l14=new JLabel();
		l14.setText("Main Dish 3..................................100/-");
		l14.setBounds(20,170,400,40);
		l14.setForeground(Color.black);
		l14.setFont(new Font("Ink Free",Font.BOLD,20));
		p1.add(l14);

		l15=new JLabel();
		l15.setText("Main Dish 4..................................100/-");
		l15.setBounds(20,210,400,40);
		l15.setForeground(Color.black);
		l15.setFont(new Font("Ink Free",Font.BOLD,20));
		p1.add(l15);

		l16=new JLabel();
		l16.setText("Main Dish 5..................................100/-");
		l16.setBounds(20,250,400,40);
		l16.setForeground(Color.black);
		l16.setFont(new Font("Ink Free",Font.BOLD,20));
		p1.add(l16);

		l17=new JLabel();
		l17.setText("Main Dish 6..................................100/-");
		l17.setBounds(20,290,400,40);
		l17.setForeground(Color.black);
		l17.setFont(new Font("Ink Free",Font.BOLD,20));
		p1.add(l17);

		l18=new JLabel();
		l18.setText("Main Dish 7..................................100/-");
		l18.setBounds(20,330,400,40);
		l18.setForeground(Color.black);
		l18.setFont(new Font("Ink Free",Font.BOLD,20));
		p1.add(l18);

		l19=new JLabel();
		l19.setText("Drinks 1.....................................100/-");
		l19.setBounds(20,90,400,40);
		l19.setForeground(Color.black);
		l19.setFont(new Font("Ink Free",Font.BOLD,20));
		p3.add(l19);

		l20=new JLabel();
		l20.setText("Drinks 2.....................................100/-");
		l20.setBounds(20,130,400,40);
		l20.setForeground(Color.black);
		l20.setFont(new Font("Ink Free",Font.BOLD,20));
		p3.add(l20);

		l21=new JLabel();
		l21.setText("Drinks 3.....................................100/-");
		l21.setBounds(20,170,400,40);
		l21.setForeground(Color.black);
		l21.setFont(new Font("Ink Free",Font.BOLD,20));
		p3.add(l21);

		l22=new JLabel();
		l22.setText("Drinks 4.....................................100/-");
		l22.setBounds(20,210,400,40);
		l22.setForeground(Color.black);
		l22.setFont(new Font("Ink Free",Font.BOLD,20));
		p3.add(l22);

		l23=new JLabel();
		l23.setText("Drinks 5.....................................100/-");
		l23.setBounds(20,250,400,40);
		l23.setForeground(Color.black);
		l23.setFont(new Font("Ink Free",Font.BOLD,20));
		p3.add(l23);

		l24=new JLabel();
		l24.setText("Drinks 6.....................................100/-");
		l24.setBounds(20,290,400,40);
		l24.setForeground(Color.black);
		l24.setFont(new Font("Ink Free",Font.BOLD,20));
		p3.add(l24);

		l25=new JLabel();
		l25.setText("Drinks 7.....................................100/-");
		l25.setBounds(20,330,400,40);
		l25.setForeground(Color.black);
		l25.setFont(new Font("Ink Free",Font.BOLD,20));
		p3.add(l25);

		//this.setVisible(true);
        
		/*b1 = new JButton("Go Back");
		b1.setFont(new Font("Arial",Font.BOLD,20));
		b1.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(28,28,28)));
		b1.setForeground(Color.white);
		b1.setBackground(new Color(28,28,28));
		b1.setFocusable(false);
		b1.setBounds(50,30,100,30);
		b1.setCursor(c);
		b1.addActionListener(this);	
		this.add(b1);*/
		
		this.add(p3);
		
	}
	 public void mouseClicked(MouseEvent e) {
		
		if(e.getSource()==l30){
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
		if(e.getSource()==l30) {
			l30.setForeground(Color.BLACK);
		}
		
	}
	public void mouseExited(MouseEvent e) {
		if(e.getSource()==l30) {
			l30.setForeground(Color.WHITE);
		}
		
	}
	/*public void actionPerformed(ActionEvent e)
		{
			if(e.getSource()==l30){
			user u=new user();
		    this.setVisible(false);
			u.setVisible(true);
		}
		
		}*/
	public static void main(String[]args) {
		menu form=new menu();
		form.show();
	}
}