import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;

public class SignUp extends JFrame implements ActionListener,MouseListener
{

    JPanel p1;
    JTextField t1,t2,t3,t4,t5;
    JPasswordField pa1,pa2;
    JLabel l,l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12;
    JRadioButton r1,r2;
    JButton b1,b2,b3;
    JCheckBox j1;
	Cursor c1;
	ImageIcon img6,img20;
	FileWriter data;
	FileWriter idPass;
	ImageIcon back=new ImageIcon(".\\Images\\backButton.png");
	JComboBox cb,cb1;
	String[] gender = {"Choose","Male","Female","Other"};
	String[] Religion = {"Choose Religion", "Islam", "Hinduism",
                "Christianity", "Sikhism", "Buddhism" };
	
    public SignUp(){
        //frame
        this.setTitle("Create An Account");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setSize(1920,1080);
		
        l6=new JLabel();
		l6.setIcon(back);
		l6.setBounds(30, 30, 33, 33);
		l6.addMouseListener(this);
		this.add(l6);
		
        p1=new JPanel();
        p1.setSize(new Dimension(1920,1080));
        p1.setBackground(new Color(189,180,139));
        p1.setLayout(null);
        this.add(p1);
		
        c1 = new Cursor(Cursor.HAND_CURSOR);
		
		l10=new JLabel();
		l10.setIcon(back);
		l10.setBounds(30, 30, 33, 33);
		l10.addMouseListener(this);
		this.add(l10);
		
        l11 = new JLabel("Gender");
        l11.setBounds(80,410,300,30);
        l11.setForeground(Color.white);
        l11.setFont(new Font("Tahoma", Font.PLAIN, 18));
		p1.add(l11);
		
		cb = new JComboBox(gender);
		cb.setBounds(150,410,150,30);
		cb.setSelectedIndex(0);
        cb.setBackground(new Color(189,180,139));
		cb.setForeground(Color.white);
		cb.setFont(new Font("Tahoma",Font.PLAIN,15));
		p1.add(cb);
		
		l12 = new JLabel("Religion");
        l12.setBounds(360,410,300,30);
        l12.setForeground(Color.white);
        l12.setFont(new Font("Tahoma", Font.PLAIN, 18));
		p1.add(l12);
		
		cb1 = new JComboBox(Religion);
		cb1.setBounds(440,410,150,30);
		cb1.setSelectedIndex(0);
        cb1.setBackground(new Color(189,180,139));
		cb1.setForeground(Color.white);
		cb1.setFont(new Font("Tahoma",Font.PLAIN,15));
		p1.add(cb1);
		
		img20 = new ImageIcon("Foodflow logo.png");
		this.setIconImage(img20.getImage());

        //account
        l1=new JLabel();
        l1.setText("Create your Account");
        l1.setForeground(Color.black);
        l1.setBounds(160,30,500,40);
        l1.setLayout(null);
        l1.setFont(new Font("Monotype Corsiva",Font.BOLD,40));
        p1.add(l1);
        
		t1 = new MyTextField();
		t1.setFont(new Font("Tahoma", Font.PLAIN, 17));
		t1.setOpaque(false);
		t1.setBounds(80,110,200,40);
		((MyTextField) t1).setHint("First Name");
		p1.add(t1);
		
		t2 = new MyTextField();
		t2.setFont(new Font("Tahoma", Font.PLAIN, 17));
		t2.setOpaque(false);
		t2.setBounds(370,110,200,40);
		((MyTextField) t2).setHint("Last Name");
		p1.add(t2);
		
		t3 = new MyTextField();
		t3.setFont(new Font("Tahoma", Font.PLAIN, 17));
		t3.setOpaque(false);
		t3.setBounds(120,230,380,40);
		((MyTextField) t3).setHint("Email");
		p1.add(t3);
		
		t4 = new MyTextField();
		t4.setFont(new Font("Tahoma", Font.PLAIN, 17));
		t4.setOpaque(false);
		t4.setBounds(120,180,380,40);
		((MyTextField) t4).setHint("Username");
		p1.add(t4);
		
		t5 = new MyTextField();
		t5.setFont(new Font("Tahoma", Font.PLAIN, 17));
		t5.setOpaque(false);
		t5.setBounds(120,450,380,40);
		((MyTextField) t5).setHint("Address");
		p1.add(t5);
		
		pa1 = new MyPasswordField();
		pa1.setFont(new Font("Tahoma", Font.PLAIN, 17));
		pa1.setOpaque(false);
		pa1.setBounds(120,280,380,40);
		((MyPasswordField) pa1).setHint("Password");
		p1.add(pa1);
		
		pa2 = new MyPasswordField();
		pa2.setFont(new Font("Tahoma", Font.PLAIN, 17));
		pa2.setOpaque(false);
		pa2.setBounds(120,330,380,40);
		((MyPasswordField) pa2).setHint("Repassword");
		p1.add(pa2);
		
		j1 = new JCheckBox("Show Password");
		j1.setFocusPainted(false);
		j1.setContentAreaFilled(false);
		j1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		j1.setCursor(c1);
		j1.setForeground(Color.white);
		j1.setBorder(null);
		j1.setBounds(120,370,380,30);
		p1.add(j1);
		j1.addActionListener(this);
		
        b1 = new MyButton();
		b1.setText("Confirm");
		b1.setFocusPainted(false);
		b1.setBounds(120,550,380,40);
		b1.setFont(new Font("Tahoma", Font.BOLD, 20));
		b1.setCursor(c1);
		((MyButton) b1).setRedius(10);
		b1.setBorder(null);
		p1.add(b1);
		b1.addActionListener(this);
		b1.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b1.setBackground(new Color(0,0,0));
                b1.setForeground(new Color(255, 255, 255));
            }
            public void mouseExited(MouseEvent e) {
                b1.setForeground(new Color(0,0,0));
                b1.setBackground(new Color(255, 255, 255));
            }
        });
		b1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getActionCommand()==b1.getActionCommand() && !t1.getText().isEmpty() && !t2.getText().isEmpty() && !t3.getText().isEmpty() && !t4.getText().isEmpty()&& !t5.getText().isEmpty()  )
					{ 
		    	    
			       	 try {
			       		 	data=new FileWriter("info.txt",true);
			       		 	idPass=new FileWriter("secret.txt",true);
			       			data.write("------------------");
			    			data.write("\nFirst Name: "+t1.getText());
			    			data.write("\nLast Name: "+t2.getText());
			    			data.write("\nEmail: "+t3.getText());
			    			data.write("\nUsername: "+t4.getText());
			    			data.write("\nAddress: "+t5.getText());
			    			data.write("\nPassword: "+pa2.getText());
			    			data.write("\n------------------");
			    			data.close();
			    			idPass.write(t4.getText()+" "+pa2.getText());
			    			idPass.write("\n");
			    			idPass.close();
			    			setVisible(false);
			    			new SignUp().setVisible(true);
			    			JOptionPane.showMessageDialog(null,"Account Created Successfully" );
			    		} catch (IOException a) {
			    		
			    		}
			    	}
			    	else {
			    		JOptionPane.showMessageDialog(null, "Please enter your data correctly");
			    	}
			}
        });
  
        
        b3=new JButton("Already have an account?Log-In");
        b3.setFont(new Font("Franklin Gothic Medium",Font.PLAIN,17));
		b3.setFocusable(false);
		b3.addActionListener(this);
		b3.setBackground(new Color(189,180,139));
		b3.setForeground(Color.black);
		b3.setBorder(BorderFactory.createEmptyBorder());
        b3.setBounds(150,600,300,20);
		b3.setCursor(c1);
        p1.add(b3);
	
		img6 = new ImageIcon("ops (3).jpg");
		l = new JLabel(img6);
	    l.setBounds(630,-170,753,1130);
	    p1.add(l);
		
    }
	 public void mouseClicked(MouseEvent e) {
		
		if(e.getSource()==l6) {
			this.setVisible(false);
			FoodCover fc=new FoodCover();
			fc.setVisible(true);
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
			SignIn s=new SignIn();
		    this.setVisible(false);
			s.setVisible(true);
			
	    }
	    else if(e.getSource()==b2) 
	    {
			FoodCover fc =new FoodCover();
		    this.setVisible(false);
			fc.setVisible(true);
			
	    }
         else if(e.getSource()==b3) 
	    {
			SignIn s =new SignIn();
		    this.setVisible(false);
			s.setVisible(true);
			
	    }	
		if(e.getSource()==j1) {
			if(j1.isSelected()) {
				pa1.setEchoChar((char)0);
				pa2.setEchoChar((char)0);
			}
			else {
				pa1.setEchoChar('●');
				pa2.setEchoChar('●');
			}
		}
    }
	
        	
}