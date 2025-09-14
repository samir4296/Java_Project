import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Waiter extends JFrame implements ActionListener
{
	JLabel l1,l2,l3,l4 ,l5,l6,l7,l8,l9,l11,l12,l13,l14,l15,l16,l17,l18,l19;
	JPanel p1,p2,p3,p4,p5,p6,p0;
	JButton b1;
	Cursor c1;
	ImageIcon img20;
	
	public Waiter(){
		
		this.setTitle("Waiter management");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(1920,1080);
		this.getContentPane().setBackground(new Color(28,28,28));
		this.setLayout(null);
		
	    img20 = new ImageIcon(".\\Images\\Foodflow logo.png");
		this.setIconImage(img20.getImage());
		
		l1=new JLabel();
		l1.setText("Waiter management");
		l1.setFont(new Font("Monotype Corsiva",Font.BOLD,60));
		l1.setForeground(Color.white);
		l1.setBounds(500,10,1000,100);
		this.add(l1);	
	

		p1=new JPanel();
		p1.setBounds(50,120,600,140);
		p1.setBackground(Color.LIGHT_GRAY);
		p1.setLayout(null);
		this.add(p1);

		p2=new JPanel();
		p2.setBounds(720,120,600,140);
		p2.setBackground(Color.LIGHT_GRAY);
		p2.setLayout(null);
		this.add(p2);

		p3=new JPanel();
		p3.setBounds(50,325,600,140);
		p3.setBackground(Color.LIGHT_GRAY);
		p3.setLayout(null);
		this.add(p3);
		
		p4=new JPanel();
		p4.setBounds(720,325,600,140);
		p4.setBackground(Color.LIGHT_GRAY);
		p4.setLayout(null);
		this.add(p4);
		
		p5=new JPanel();
		p5.setBounds(50,535,600,140);
		p5.setBackground(Color.LIGHT_GRAY);
		p5.setLayout(null);
		this.add(p5);


        p6=new JPanel();
		p6.setBounds(720,535,600,140);
		p6.setBackground(Color.LIGHT_GRAY);
		p6.setLayout(null);
		this.add(p6);



		l2=new JLabel();
		l2.setText("Name: Mohammad Sohel . Num:01767890106");
		l2.setBounds(50,65,450,40);
		l2.setForeground(Color.black);
		l2.setFont(new Font("Arial",Font.BOLD,20));
		p1.add(l2);

		l3=new JLabel();
		l3.setText("Name: Mohammad Rasel . Num:01309876537");
		l3.setBounds(50,95,450,40);
		l3.setForeground(Color.black);
		l3.setFont(new Font("Arial",Font.BOLD,20));
		p1.add(l3);

		l4=new JLabel();
		l4.setText("Table no-1 & 2  ");
		l4.setBounds(160,15,450,40);
		l4.setForeground(Color.black);
		l4.setFont(new Font("Arial",Font.BOLD,30));
		p1.add(l4);

		l4=new JLabel();
		l4.setText("Table no-3 & 4  ");
		l4.setBounds(160,15,450,40);
		l4.setForeground(Color.black);
		l4.setFont(new Font("Arial",Font.BOLD,30));
		p2.add(l4);

		l5=new JLabel();
		l5.setText("Name:Shahadat Hoshen . Num:01784748408");
		l5.setBounds(50,65,450,40);
		l5.setForeground(Color.black);
		l5.setFont(new Font("Arial",Font.BOLD,20));
		p2.add(l5);

		l6=new JLabel();
		l6.setText("Name: Saddam Sakib . Num:01768930275");
		l6.setBounds(50,95,450,40);
		l6.setForeground(Color.black);
		l6.setFont(new Font("Arial",Font.BOLD,20));
		p2.add(l6);

		l7=new JLabel();
		l7.setText("Table no-5 & 6 ");
		l7.setBounds(160,15,450,40);
		l7.setForeground(Color.black);
		l7.setFont(new Font("Arial",Font.BOLD,30));
		p3.add(l7);

		l8=new JLabel();
		l8.setText("Name:Fahim shahariyar . Num:01711002299");
		l8.setBounds(50,65,450,40);
		l8.setForeground(Color.black);
		l8.setFont(new Font("Arial",Font.BOLD,20));
		p3.add(l8);

		l9=new JLabel();
		l9.setText("Name:Nazmus Sakib . Num:017112223333");
		l9.setBounds(50,95,450,40);
		l9.setForeground(Color.black);
		l9.setFont(new Font("Arial",Font.BOLD,20));
		p3.add(l9);

		l11=new JLabel();
		l11.setText("Table no-7 & 8 ");
		l11.setBounds(160,15,450,40);
		l11.setForeground(Color.black);
		l11.setFont(new Font("Arial",Font.BOLD,30));
		p4.add(l11);

		l12=new JLabel();
		l12.setText("Name:Rishat Kabir . Num:01789287840");
		l12.setBounds(50,65,450,40);
		l12.setForeground(Color.black);
		l12.setFont(new Font("Arial",Font.BOLD,20));
		p4.add(l12);

		l13=new JLabel();
		l13.setText("Name:Dip kundu . Num:0178477890");
		l13.setBounds(50,95,450,40);
		l13.setForeground(Color.black);
		l13.setFont(new Font("Arial",Font.BOLD,20));
		p4.add(l13);
		
		l14=new JLabel();
		l14.setText("VIP Table- 09 ");
		l14.setBounds(180,15,450,40);
		l14.setForeground(Color.black);
		l14.setFont(new Font("Arial",Font.BOLD,30));
		p5.add(l14);

		l15=new JLabel();
		l15.setText("Name:Mumit Islam . Num:01701928734");
		l15.setBounds(50,65,450,40);
		l15.setForeground(Color.black);
		l15.setFont(new Font("Arial",Font.BOLD,20));
		p5.add(l15);

		l16=new JLabel();
		l16.setText("Name:Shahariyar Anik . Num:01789693740");
		l16.setBounds(50,95,450,40);
		l16.setForeground(Color.black);
		l16.setFont(new Font("Arial",Font.BOLD,20));
		p5.add(l16);

		l17=new JLabel();
		l17.setText("VIP Table- 10 ");
		l17.setBounds(180,15,450,40);
		l17.setForeground(Color.black);
		l17.setFont(new Font("Arial",Font.BOLD,30));
		p6.add(l17);

		l18=new JLabel();
		l18.setText("Name:Faiyaz Ali Khan . Num:0171234567");
		l18.setBounds(50,65,450,40);
		l18.setForeground(Color.black);
		l18.setFont(new Font("Arial",Font.BOLD,20));
		p6.add(l18);

		l19=new JLabel();
		l19.setText("Name:Jubayer Fahim . Num:01709876543");
		l19.setBounds(50,95,450,40);
		l19.setForeground(Color.black);
		l19.setFont(new Font("Arial",Font.BOLD,20));
		p6.add(l19);

		c1 = new Cursor(Cursor.HAND_CURSOR);

		b1 = new JButton("Back");
		b1.setFont(new Font("Arial",Font.BOLD,20));
		b1.setBorder(BorderFactory.createEtchedBorder(Color.white, new Color(28,28,28)));
		b1.setForeground(Color.white);
		b1.setBackground(new Color(28,28,28));
		b1.setFocusable(false);
		b1.setBounds(50,30,100,30);
		b1.setCursor(c1);
		b1.addActionListener(this);	
		this.add(b1);
		
		
	
	}
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==b1){
			this.setVisible(false);
			management ma=new management();
			ma.setVisible(true);
		}
		
		

	}
	public static void main(String[]args) {
		Waiter form=new Waiter();
		form.show();
	}
}