import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class fastfood_Specialist extends JFrame implements ActionListener
{
	    JLabel l,l1,l2,l3,l4,l5,l6;
		JTextField t1,t2,t3,t4;
		JButton b1,b2,b3,b4,b5; 
		JPanel p1,p2;
		DefaultTableModel d;
		Cursor c1;
		JTable tb;
		String[] columns = {"Chef Name","chef Number"};
		String[] rows = new String [2];
		JScrollPane sc;
		ImageIcon img20;
	
		public fastfood_Specialist()
		{
		super("Chief Management");
		this.setSize(1920,1080);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		img20 = new ImageIcon(".\\Images\\Foodflow logo.png");
		this.setIconImage(img20.getImage());
		
		p1 = new JPanel();
		p1.setSize(new Dimension(1920,1080));
		p1.setBackground(new Color(28,28,28));
		p1.setLayout(null);

		//tb.setEnabled(false);

		tb = new JTable();
		d = new DefaultTableModel();
		d.setColumnIdentifiers(columns);
		
		tb.setSelectionBackground(Color.LIGHT_GRAY);
		tb.setModel(d);
		tb.setFont(new Font("Times New Roman",Font.BOLD,15));
		tb.setBackground(Color.white);
		tb.setRowHeight(40);

		sc = new JScrollPane(tb);
		sc.setBounds(250,360,850,280);
		p1.add(sc);

        l = new JLabel("fastfood Specialist Management");
		l.setFont(new Font("Monotype Corsiva",Font.BOLD,40));
		l.setForeground(Color.white);
		l.setBounds(530,60,500,50);
		p1.add(l);
		
		l1 = new JLabel("Chief Name:");
		l1.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
		l1.setForeground(Color.white);
		l1.setBounds(300,150,300,50);
		p1.add(l1);
		
	    l2 = new JLabel("Chief Number:");
		l2.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
		l2.setForeground(Color.white);
		l2.setBounds(700,150,300,50);
		p1.add(l2);
		
		t1 = new JTextField();
		t1.setBounds(430,160,200,30);
		t1.setFont(new Font("Times New Roman",Font.PLAIN,20));
		t1.setBackground(Color.LIGHT_GRAY);
		t1.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		p1.add(t1);
		
		t2 = new JTextField();
		t2.setBounds(860,160,200,30);
		t2.setFont(new Font("Times New Roman",Font.PLAIN,20));
		t2.setBackground(Color.LIGHT_GRAY);
		t2.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		p1.add(t2);
		
        c1 = new Cursor(Cursor.HAND_CURSOR);
		
		b1 = new JButton("Insert");
		b1.setFont(new Font("Times New Roman",Font.BOLD,20));
		b1.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		b1.setForeground(Color.black);
		b1.setBackground(Color.LIGHT_GRAY);
		b1.setFocusable(false);
		b1.setBounds(200,250,150,30);
		b1.setCursor(c1);
		b1.addActionListener(this);	
		p1.add(b1);
		
		
		b2 = new JButton("Clear");
		b2.setFont(new Font("Times New Roman",Font.BOLD,20));
		b2.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		b2.setForeground(Color.black);
		b2.setBackground(Color.LIGHT_GRAY);
		b2.setFocusable(false);
		b2.setBounds(400,250,150,30);
		b2.setCursor(c1);
		b2.addActionListener(this);	
		p1.add(b2);
		
		b3 = new JButton("Update");
		b3.setFont(new Font("Times New Roman",Font.BOLD,20));
		b3.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		b3.setForeground(Color.black);
		b3.setBackground(Color.LIGHT_GRAY);
		b3.setFocusable(false);
		b3.setBounds(600,250,150,30);
		b3.setCursor(c1);
		b3.addActionListener(this);	
		p1.add(b3);
		
		b4 = new JButton("Remove");
		b4.setFont(new Font("Times New Roman",Font.BOLD,20));
		b4.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		b4.setForeground(Color.black);
		b4.setBackground(Color.LIGHT_GRAY);
		b4.setFocusable(false);
		b4.setBounds(800,250,150,30);
		b4.setCursor(c1);
		b4.addActionListener(this);	
		p1.add(b4);
		
		b5 = new JButton("Back");
		b5.setFont(new Font("Times New Roman",Font.BOLD,20));
		b5.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		b5.setForeground(Color.black);
		b5.setBackground(Color.LIGHT_GRAY);
		b5.setFocusable(false);
		b5.setBounds(1000,250,150,30);
		b5.setCursor(c1);
		b5.addActionListener(this);	
		p1.add(b5);
        this.add(p1);	
       	
        tb.addMouseListener(new MouseAdapter()
		{
			public void mouseClicked(MouseEvent m)
			{
				int numberOfRow = tb.getSelectedRow();
				
				String RName = d.getValueAt(numberOfRow,0).toString();
				String RId = d.getValueAt(numberOfRow,1).toString();
				
				t1.setText(RName);
				t2.setText(RId);
			}
		});		
		}
		
		public void actionPerformed(ActionEvent e)
		{
			if(e.getSource()==b1)
			{
			   rows[0] = t1.getText();
			   rows[1] = t2.getText();
			   d.addRow(rows);
		    }
			else if(e.getSource()==b2)
			{
			    t1.setText("");
			    t2.setText("");
		    }
			
			else if(e.getSource()==b4)
			{
			 int numberOfRow = tb.getSelectedRow();
			 
			 if(numberOfRow>=0)
			 {
				 d.removeRow(numberOfRow);
			 }
			 else
			 {
				 JOptionPane.showMessageDialog(null,"No row has been selected","This is a massage box",0);
			 }
			}
			else if(e.getSource()==b3)
			{
			    int numberOfRow = tb.getSelectedRow();
				
				String RName = t1.getText();
				String RId = t2.getText();
				
				d.setValueAt(RName,numberOfRow,0);
				d.setValueAt(RId,numberOfRow,1);
		    }
			if(e.getSource()==b5) {
				this.setVisible(false);
				Cheif_management c=new Cheif_management();
				c.show();
			}
		}
	public static void main(String [] args)
	{
		fastfood_Specialist form = new fastfood_Specialist();
		form.show();
		//form.setVisible(true);
	}	
		
}