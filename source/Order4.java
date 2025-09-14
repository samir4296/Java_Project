import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Order4 extends JFrame implements ActionListener,MouseListener
{
	JPanel p1;
    JLabel l2,l3,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15,l16,l17,l18,l19;
    JButton b1,b2,b3,b4,b5,b6,b7;
	Cursor c1;
	ImageIcon img10,img20;
	ImageIcon back=new ImageIcon(".\\Images\\backButton.png");
	
	public Order4()
	{
		super("Order4");
        this.setSize(1920,1080);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
        
        img20 = new ImageIcon("Foodflow logo.png");
		this.setIconImage(img20.getImage());
		
        c1 = new Cursor(Cursor.HAND_CURSOR);
		
		p1=new JPanel();
        p1.setSize(new Dimension(500,500));
        p1.setBackground(Color.white);
        p1.setLayout(null);
        
		l6=new JLabel();
		l6.setIcon(back);
		l6.setBounds(30, 30, 33, 33);
		l6.addMouseListener(this);
		p1.add(l6);
		
		l2=new JLabel();
        l2.setText("Salad");
        l2.setForeground(Color.black);
        l2.setBounds(535,30,500,40);
        l2.setLayout(null);
        l2.setFont(new Font("Monotype Corsiva",Font.BOLD,60));
        p1.add(l2);
		
		l3=new JLabel();
        l3.setText("What type Salad would you like to order?");
        l3.setForeground(Color.black);
        l3.setBounds(450,90,500,50);
        l3.setLayout(null);
        l3.setFont(new Font("Monotype Corsiva",Font.PLAIN,30));
        p1.add(l3);
		
		l8=new JLabel();
        l8.setText("Green Salad");
        l8.setForeground(Color.black);
        l8.setBounds(50,510,500,40);
        l8.setLayout(null);
        l8.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
        p1.add(l8);
		
		l9=new JLabel();
        l9.setText("Salmon Salad");
        l9.setForeground(Color.black);
        l9.setBounds(280,510,500,40);
        l9.setLayout(null);
        l9.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
        p1.add(l9);
		
		l10=new JLabel();
        l10.setText("Pasta Salad");
        l10.setForeground(Color.black);
        l10.setBounds(510,510,500,40);
        l10.setLayout(null);
        l10.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
        p1.add(l10);
		
		l11=new JLabel();
        l11.setText("Seafood Salad");
        l11.setForeground(Color.black);
        l11.setBounds(720,510,500,40);
        l11.setLayout(null);
        l11.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
        p1.add(l11);
		
		l12=new JLabel();
        l12.setText("Vagetable Salad");
        l12.setForeground(Color.black);
        l12.setBounds(930,510,500,40);
        l12.setLayout(null);
        l12.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
        p1.add(l12);
		
		l13=new JLabel();
        l13.setText("Potato Salad");
        l13.setForeground(Color.black);
        l13.setBounds(1170,510,500,40);
        l13.setLayout(null);
        l13.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
        p1.add(l13);
		
		l14=new JLabel();
        l14.setText("Price: 100/= ");
        l14.setForeground(Color.black);
        l14.setBounds(60,540,500,40);
        l14.setLayout(null);
        l14.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
        p1.add(l14);
		
		l15=new JLabel();
        l15.setText("Price: 100/= ");
        l15.setForeground(Color.black);
        l15.setBounds(280,540,500,40);
        l15.setLayout(null);
        l15.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
        p1.add(l15);
		
		l16=new JLabel();
        l16.setText("Price: 100/= ");
        l16.setForeground(Color.black);
        l16.setBounds(520,540,500,40);
        l16.setLayout(null);
        l16.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
        p1.add(l16);
		
		l17=new JLabel();
        l17.setText("Price: 100/= ");
        l17.setForeground(Color.black);
        l17.setBounds(730,540,500,40);
        l17.setLayout(null);
        l17.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
        p1.add(l17);
		
		l18=new JLabel();
        l18.setText("Price: 100/= ");
        l18.setForeground(Color.black);
        l18.setBounds(950,540,500,40);
        l18.setLayout(null);
        l18.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
        p1.add(l18);
		
		l19=new JLabel();
        l19.setText("Price: 100/= ");
        l19.setForeground(Color.black);
        l19.setBounds(1170,540,500,40);
        l19.setLayout(null);
        l19.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
        p1.add(l19);
		
		b1 = new JButton(new ImageIcon("grren salad (1).jpg"));
		b1.setBounds(30,200,200,300);
		b1.setCursor(c1);
		b1.addActionListener(this);
		p1.add(b1);
		
		b2 = new JButton(new ImageIcon("salmon salad (1).jpg"));
		b2.setBounds(250,200,200,300);
		b2.setCursor(c1);
		b2.addActionListener(this);
		p1.add(b2);
		
		b3 = new JButton(new ImageIcon("pasata salad (1).jpg"));
		b3.setBounds(470,200,200,300);
		b3.setCursor(c1);
		b3.addActionListener(this);
		p1.add(b3);
		
		b4 = new JButton(new ImageIcon("seafood salad (1).jpg"));
		b4.setBounds(690,200,200,300);
		b4.setCursor(c1);
		b4.addActionListener(this);
		p1.add(b4);
		
		b5 = new JButton(new ImageIcon("vegetable salad (1).jpg"));
		b5.setBounds(910,200,200,300);
		b5.setCursor(c1);
		b5.addActionListener(this);
		p1.add(b5);
		
		b6 = new JButton(new ImageIcon("potato salad (1).jpg"));
		b6.setBounds(1130,200,200,300);
		b6.setCursor(c1);
		b6.addActionListener(this);
		p1.add(b6);
		
		this.add(p1);
	}
	 public void mouseClicked(MouseEvent e) {
		
		if(e.getSource()==l6) {
			Order o=new Order();
		    this.setVisible(false);
			o.setVisible(true);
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
	 public void actionPerformed(ActionEvent e) 
	{
        if(e.getSource()==b1) 
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
			
	    }
		if(e.getSource()==b2) 
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
	    }
		if(e.getSource()==b3) 
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
	    }
		if(e.getSource()==b4) 
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
	    }
		if(e.getSource()==b5) 
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
	    }
		if(e.getSource()==b6) 
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
	    }
		
    }
	public static void main(String[]args) {
		Order4 form=new Order4();
		form.show();
	}
}   

