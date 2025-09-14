import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
public class Cheif_management extends JFrame implements ActionListener,MouseListener
{
	JButton b1,b2,b3,b4,b5,b6,b7,b8;
	JPanel p1;
	//ImageIcon food=new ImageIcon("food.png");
	JLabel l1,l2,l3,l6;
	DefaultTableModel d;
	JTable tb;
	String[] columns = {"Chief Name","Chief Number"};
	String[] rows = new String [2];
	JScrollPane sc;
	Cursor c1;
	JTextField t1,t2;
	ImageIcon img20;
	ImageIcon back = new ImageIcon(".\\Images\\back1.png");
	
	public Cheif_management(){
		//Frame
		this.setTitle("Chief Management");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(new Dimension(1920,1080));
		this.setLayout(null);
		this.getContentPane().setBackground(new Color(28,28,28));
		
		img20 = new ImageIcon("Foodflow logo.png");
		this.setIconImage(img20.getImage());
		
		c1 = new Cursor(Cursor.HAND_CURSOR);
		//panel
		p1=new JPanel();
		p1.setSize(1920,1080);
		p1.setBackground(new Color(28,28,28));
		p1.setLayout(null);
		this.add(p1);
		
		l6=new JLabel();
		l6.setIcon(back);
		l6.setBounds(30, 30, 33, 33);
		l6.addMouseListener(this);
		p1.add(l6);
		
		tb = new JTable();
		d = new DefaultTableModel();
		d.setColumnIdentifiers(columns);
		
		tb.setSelectionBackground(Color.LIGHT_GRAY);
		tb.setModel(d);
		tb.setFont(new Font("Times New Roman",Font.BOLD,15));
		tb.setBackground(Color.white);
		tb.setRowHeight(40);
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

		sc = new JScrollPane(tb);
		sc.setBounds(200,360,950,280);
		p1.add(sc);
		
		
		t1 = new MyTextField();
		t1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		t1.setForeground(Color.white);
		t1.setOpaque(false);
		t1.setBounds(250,150,380,40);
		((MyTextField) t1).setHint("Chief Name");
		p1.add(t1);
		
		t2 = new MyTextField();
		t2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		t2.setForeground(Color.white);
		t2.setOpaque(false);
		t2.setBounds(700,150,380,40);
		((MyTextField) t2).setHint("Chief Number");
		p1.add(t2);
		
		l1 = new JLabel("Chief Management");
		l1.setFont(new Font("Monotype Corsiva",Font.BOLD,45));
		l1.setForeground(Color.white);
		l1.setBounds(500,60,500,50);
		p1.add(l1);
		
		b4 = new MyButton();
		b4.setText("Insert");
		b4.setFocusPainted(false);
		b4.setBounds(200,250,150,35);
		b4.setFont(new Font("Tahoma", Font.BOLD, 20));
		b4.setCursor(c1);
		((MyButton) b4).setRedius(8);
		b4.setBorder(null);;
		p1.add(b4);
		b4.addActionListener(this);
		b4.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b4.setBackground(new Color(28,28,28));
                b4.setForeground(new Color(255, 255, 255));
            }
            public void mouseExited(MouseEvent e) {
                b4.setForeground(new Color(28,28,28));
                b4.setBackground(new Color(255, 255, 255));
            }
        });
		b5 = new MyButton();
		b5.setText("Clear");
		b5.setFocusPainted(false);
		b5.setBounds(400,250,150,35);
		b5.setFont(new Font("Tahoma", Font.BOLD, 20));
		b5.setCursor(c1);
		((MyButton) b5).setRedius(8);
		b5.setBorder(null);;
		p1.add(b5);
		b5.addActionListener(this);
		b5.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b5.setBackground(new Color(28,28,28));
                b5.setForeground(new Color(255, 255, 255));
            }
            public void mouseExited(MouseEvent e) {
                b5.setForeground(new Color(28,28,28));
                b5.setBackground(new Color(255, 255, 255));
            }
        });
		b6 = new MyButton();
		b6.setText("Update");
		b6.setFocusPainted(false);
		b6.setBounds(600,250,150,35);
		b6.setFont(new Font("Tahoma", Font.BOLD, 20));
		b6.setCursor(c1);
		((MyButton) b6).setRedius(8);
		b6.setBorder(null);;
		p1.add(b6);
		b6.addActionListener(this);
		b6.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b6.setBackground(new Color(28,28,28));
                b6.setForeground(new Color(255, 255, 255));
            }
            public void mouseExited(MouseEvent e) {
                b6.setForeground(new Color(28,28,28));
                b6.setBackground(new Color(255, 255, 255));
            }
        });
		b7 = new MyButton();
		b7.setText("Remove");
		b7.setFocusPainted(false);
		b7.setBounds(800,250,150,35);
		b7.setFont(new Font("Tahoma", Font.BOLD, 20));
		b7.setCursor(c1);
		((MyButton) b7).setRedius(8);
		b7.setBorder(null);;
		p1.add(b7);
		b7.addActionListener(this);
		b7.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b7.setBackground(new Color(28,28,28));
                b7.setForeground(new Color(255, 255, 255));
            }
            public void mouseExited(MouseEvent e) {
                b7.setForeground(new Color(28,28,28));
                b7.setBackground(new Color(255, 255, 255));
            }
        });
		b8 = new MyButton();
		b8.setText("Search");
		b8.setFocusPainted(false);
		b8.setBounds(1000,250,150,35);
		b8.setFont(new Font("Tahoma", Font.BOLD, 20));
		b8.setCursor(c1);
		((MyButton) b8).setRedius(8);
		b8.setBorder(null);;
		p1.add(b8);
		b8.addActionListener(this);
		b8.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b8.setBackground(new Color(28,28,28));
                b8.setForeground(new Color(255, 255, 255));
            }
            public void mouseExited(MouseEvent e) {
                b8.setForeground(new Color(28,28,28));
                b8.setBackground(new Color(255, 255, 255));
            }
        });
		/*
		l2 = new JLabel("Chief Name:");
		l2.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
		l2.setForeground(Color.white);
		l2.setBounds(350,150,300,50);
		p1.add(l2);
		
	    l3 = new JLabel("Chief Number:");
		l3.setFont(new Font("Monotype Corsiva",Font.BOLD,25));
		l3.setForeground(Color.white);
		l3.setBounds(840,150,300,50);
		p1.add(l3);

		t1 = new JTextField();
		t1.setBounds(570,160,200,30);
		t1.setFont(new Font("Times New Roman",Font.PLAIN,20));
		t1.setBackground(Color.LIGHT_GRAY);
		t1.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		this.add(t1);
		
		t2 = new JTextField();
		t2.setBounds(1000,160,200,30);
		t2.setFont(new Font("Times New Roman",Font.PLAIN,20));
		t2.setBackground(Color.LIGHT_GRAY);
		t2.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		this.add(t2);
	
		b1=new JButton("Fast Food Specialist");
		b1.setFont(new Font("Ink Free",Font.BOLD,20));
		b1.setForeground(Color.black);
		b1.setBounds(100,100,200,100);
		b1.setBackground(Color.LIGHT_GRAY);
		b1.setBorder(BorderFactory.createLineBorder(new Color(28,28,28)));
		b1.setFocusable(false);
		b1.addActionListener(this);
		this.setVisible(true);
		p1.add(b1);
		
		b2=new JButton("Set Menu Specialist");
		b2.setFont(new Font("Ink Free",Font.BOLD,20));
		b2.setForeground(Color.black);
		b2.setBounds(100,300,200,100);
		b2.setBackground(Color.LIGHT_GRAY);
		b2.setBorder(BorderFactory.createLineBorder(new Color(28,28,28)));
		b2.setFocusable(false);
		b2.addActionListener(this);
		this.setVisible(true);
		p1.add(b2);
		
		b3=new JButton("Drinks Specialist");
		b3.setFont(new Font("Ink Free",Font.BOLD,20));
		b3.setForeground(Color.black);
		b3.setBounds(100,500,200,100);
		b3.setBackground(Color.LIGHT_GRAY);
		b3.setBorder(BorderFactory.createLineBorder(new Color(28,28,28)));
		b3.setFocusable(false);
		b3.addActionListener(this);
		this.setVisible(true);
		p1.add(b3);
		
		b1 = new MyButton();
		b1.setText("Log in");
		b1.setFocusPainted(false);
		b1.setBounds(45,400,340,40);
		b1.setFont(new Font("Tahoma", Font.BOLD, 20));
		b1.setCursor(c1);
		((MyButton) b1).setRedius(8);
		b1.setBorder(null);;
		p1.add(b1);
		b1.addActionListener(this);
		b1.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b1.setBackground(new Color(33,22,16));
                b1.setForeground(new Color(255, 255, 255));
            }
            public void mouseExited(MouseEvent e) {
                b1.setForeground(new Color(33,22,16));
                b1.setBackground(new Color(255, 255, 255));
            }
        });
		
		
		b5 = new JButton("Clear");
		b5.setFont(new Font("Times New Roman",Font.BOLD,20));
		b5.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		b5.setForeground(Color.black);
		b5.setBackground(Color.LIGHT_GRAY);
		b5.setFocusable(false);
		b5.setBounds(400,250,150,30);
		b5.addActionListener(this);	
		p1.add(b5);
		
		b6 = new JButton("Update");
		b6.setFont(new Font("Times New Roman",Font.BOLD,20));
		b6.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		b6.setForeground(Color.black);
		b6.setBackground(Color.LIGHT_GRAY);
		b6.setFocusable(false);
		b6.setBounds(600,250,150,30);
		b6.addActionListener(this);	
		p1.add(b6);
		
		b7 = new JButton("Remove");
		b7.setFont(new Font("Times New Roman",Font.BOLD,20));
		b7.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		b7.setForeground(Color.black);
		b7.setBackground(Color.LIGHT_GRAY);
		b7.setFocusable(false);
		b7.setBounds(800,250,150,30);
		b7.addActionListener(this);	
		p1.add(b7);
		
		b8 = new JButton("Search");
		b8.setFont(new Font("Times New Roman",Font.BOLD,20));
		b8.setBorder(BorderFactory.createEtchedBorder(Color.WHITE, new Color(32,182,199)));
		b8.setForeground(Color.black);
		b8.setBackground(Color.LIGHT_GRAY);
		b8.setFocusable(false);
		b8.setBounds(1000,250,150,30);
		b8.addActionListener(this);	
        p1.add(b8);	
			
		//Label
		/*l1=new JLabel();
		l1.setIcon(food);
		l1.setBounds(650,-70,1000,1000);
		this.add(l1);*/
		
	}
	public void mouseClicked(MouseEvent e) {
		
		if(e.getSource()==l6) {
			this.setVisible(false);
			management ma=new management();
			ma.setVisible(true);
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
	
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==b1){
			this.setVisible(false);
			fastfood_Specialist ff=new fastfood_Specialist();
			ff.setVisible(true);
		}
		else if(e.getSource()==b2){
			this.setVisible(false);
			Menu_Specialist ms=new Menu_Specialist();
			ms.setVisible(true);
		}
		else if(e.getSource()==b8){
			this.setVisible(false);
			management ma=new management();
			ma.setVisible(true);
		}
		else if(e.getSource()==b3){
			this.setVisible(false);
			Drinks_Specialist ds=new Drinks_Specialist();
			ds.setVisible(true);
		}
		if(e.getSource()==b4)
		{
		   rows[0] = t1.getText();
		   rows[1] = t2.getText();
		   d.addRow(rows);
	    }
		else if(e.getSource()==b5)
		{
		    t1.setText("");
		    t2.setText("");
	    }
		else if(e.getSource()==b7)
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
		else if(e.getSource()==b6)
		{
		    int numberOfRow = tb.getSelectedRow();
			
			String RName = t1.getText();
			String RId = t2.getText();
			
			d.setValueAt(RName,numberOfRow,0);
			d.setValueAt(RId,numberOfRow,1);
	    }
	}
	public static void main(String [] args)
	{
		Cheif_management form = new Cheif_management();
		form.show();
		//form.setVisible(true);
	}	
}