import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Order7 extends JFrame implements ActionListener
{
	JPanel p1;
    JLabel l1,l2,l3;
    JButton b1,b2;
	JRadioButton r1,r2,r3,r4,r5,r6,r7,r8,r9;
	ButtonGroup grp;
	Cursor c1;
	
	public Order7()
	{
		super("Order");
        this.setSize(800,500);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
        

        c1 = new Cursor(Cursor.HAND_CURSOR);
		
		p1=new JPanel();
        p1.setSize(new Dimension(800,600));
        p1.setBackground(Color.white);
        p1.setLayout(null);
        this.add(p1);
		
		l1=new JLabel();
        l1.setText("Order Food");
        l1.setForeground(Color.black);
        l1.setBounds(250,30,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Franklin Gothic Medium",Font.BOLD,30));
        p1.add(l1);
		
		l1=new JLabel();
        l1.setText("Those type are available for Hors d'euvres");
        l1.setForeground(Color.black);
        l1.setBounds(55,90,500,30);
        l1.setLayout(null);
        l1.setFont(new Font("Arial",Font.PLAIN,20));
        p1.add(l1);
		
		grp = new ButtonGroup();
		
		r1=new JRadioButton("Small Skewers    Cost:100/=");
        r1.setForeground(Color.black);
        r1.setBackground(Color.white);
        r1.setBounds(75,130,200,40);
		r1.setFocusable(false);
        r1.setFont(new Font("Franklin Gothic Medium",Font.PLAIN,15));
		r1.addActionListener(this);
        p1.add(r1);
		
		r2=new JRadioButton("Meatballs    Cost:100/=");
        r2.setForeground(Color.black);
        r2.setBackground(Color.white);
		r2.setFocusable(false);
        r2.setBounds(75,160,200,30);
        r2.setFont(new Font("Franklin Gothic Medium",Font.PLAIN,15));
		r2.addActionListener(this);
        p1.add(r2);
		
		r3=new JRadioButton("Wrapped Hors D'euvres    Cost:100/=");
        r3.setForeground(Color.black);
		r3.setBackground(Color.white);
		r3.setFocusable(false);
        r3.setBounds(75,190,200,30);
        r3.setFont(new Font("Franklin Gothic Medium",Font.PLAIN,15));
		r3.addActionListener(this);
        p1.add(r3);
		
		r4=new JRadioButton("Filled Dough      Cost:100/=");
        r4.setForeground(Color.black);
		r4.setBackground(Color.white);
		r4.setFocusable(false);
        r4.setBounds(75,220,200,30);     
        r4.setFont(new Font("Franklin Gothic Medium",Font.PLAIN,15));
		r4.addActionListener(this);
        p1.add(r4);
		
		r5=new JRadioButton("Canapes           Cost:100/=");
        r5.setForeground(Color.black);
		r5.setBackground(Color.white);
		r5.setFocusable(false);
        r5.setBounds(75,250,200,30);      
        r5.setFont(new Font("Franklin Gothic Medium",Font.PLAIN,15));
		r2.addActionListener(this);
        p1.add(r5);
		
		r6=new JRadioButton("Crudites         Cost:100/=");
        r6.setForeground(Color.black);
		r6.setBackground(Color.white);
		r6.setFocusable(false);
        r6.setBounds(75,280,200,30);
        r6.setFont(new Font("Franklin Gothic Medium",Font.PLAIN,15));
		r6.addActionListener(this);
        p1.add(r6);
		
		r7=new JRadioButton("Dips             Cost:100/=");
        r1.setForeground(Color.black);
        r1.setBackground(Color.white);
        r1.setBounds(75,130,200,40);
		r1.setFocusable(false);
        r1.setFont(new Font("Franklin Gothic Medium",Font.PLAIN,15));
		r1.addActionListener(this);
        p1.add(r1);
		
		r8=new JRadioButton("Cavier           Cost:100/=");
        r1.setForeground(Color.black);
        r1.setBackground(Color.white);
        r1.setBounds(75,130,200,40);
		r1.setFocusable(false);
        r1.setFont(new Font("Franklin Gothic Medium",Font.PLAIN,15));
		r1.addActionListener(this);
        p1.add(r1);
		
		r9=new JRadioButton("Sushi            Cost:100/=");
        r1.setForeground(Color.black);
        r1.setBackground(Color.white);
        r1.setBounds(75,130,200,40);
		r1.setFocusable(false);
        r1.setFont(new Font("Franklin Gothic Medium",Font.PLAIN,15));
		r1.addActionListener(this);
        p1.add(r1);

        grp.add(r1);
        grp.add(r2);
        grp.add(r3);
        grp.add(r4);
        grp.add(r5);
        grp.add(r6);
        grp.add(r7);
        grp.add(r8);
        grp.add(r9);
		
		
		b1=new JButton("Back");
        b1.setBounds(70,350,90,30);
        b1.setBackground(new Color(0,105,150));
        b1.setForeground(Color.white);
		b1.setFocusable(false);
		b1.addActionListener(this);
        b1.setFont(new Font("Franklin Gothic Medium",Font.BOLD,20));
		b1.setCursor(c1);
        p1.add(b1);
		
		b2=new JButton("Ok");
        b2.setBounds(300,350,90,30);
        b2.setBackground(new Color(0,105,150));
        b2.setForeground(Color.white);
		b2.setFocusable(false);
		b2.addActionListener(this);
        b2.setFont(new Font("Franklin Gothic Medium",Font.BOLD,20));
		b2.setCursor(c1);
        p1.add(b2);
	}
	
	 public void actionPerformed(ActionEvent e) 
	{
        if(e.getSource()==b1) 
	    {
			Order o=new Order();
		    this.setVisible(false);
			o.setVisible(true);
			
	    }	
		if(e.getActionCommand()==b2.getActionCommand() &&  (r1.isSelected() ))  
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
			
	    }
        if(e.getActionCommand()==b2.getActionCommand() &&  (r2.isSelected() ))  
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
			
	    }
        if(e.getActionCommand()==b2.getActionCommand() &&  (r3.isSelected() ))  
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
			
	    }
        if(e.getActionCommand()==b2.getActionCommand() &&  (r4.isSelected() ))  
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
			
	    }
        if(e.getActionCommand()==b2.getActionCommand() &&  (r5.isSelected() ))  
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
	    }
        if(e.getActionCommand()==b2.getActionCommand() &&  (r6.isSelected() ))  
	    {
            Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
			
	    }
        
        if(e.getActionCommand()==b2.getActionCommand() &&  (r7.isSelected() ))  
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
			
	    }	
        if(e.getActionCommand()==b2.getActionCommand() &&  (r8.isSelected() ))  
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
			
	    }
        if(e.getActionCommand()==b2.getActionCommand() &&  (r9.isSelected() ))  
	    {
			Payment p=new Payment();
		    this.setVisible(false);
			p.setVisible(true);
			
	    }			
    }
	/*public static void main(String[]args) {
		knowUs k=new knowUs();
		k.show();
	}*/
}   
