import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.time.format.*;
import java.util.*;

public class SignIn extends JFrame implements ActionListener,MouseListener
{
		JLabel l,l1,l2,l3,l4,l5,l6;
		JTextField t1,t2;
		JButton b,b1,b2; 
		JPanel p1,p2;
		JPasswordField pf;
		JCheckBox c;
		Cursor c1;
        ImageIcon img,img20;
		ImageIcon back=new ImageIcon(".\\Images\\backButton.png");
		
	public SignIn()
	{
		super("Login");
		this.setSize(1920,1080);
		this.setLocationRelativeTo(null);
		this.setLayout(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.getContentPane().setBackground(new Color(109,109,121));
		
		img20 = new ImageIcon("Foodflow logo.png");
		this.setIconImage(img20.getImage());
		
		p1 = new JPanel();
		p1.setBounds(80,80,430,550);
		p1.setBackground(new Color(33,22,16));
		p1.setLayout(null);
        this.add(p1);
		
		l1 = new JLabel("User Login");
		l1.setFont(new Font("Monotype Corsiva",Font.BOLD,50));
		l1.setForeground(Color.white);
		l1.setBounds(100,50,300,50);
		p1.add(l1);
		
		l4=new JLabel();
		l4.setFont(new Font("Times New Roman",Font.BOLD,12));
		l4.setForeground(Color.red);
		l4.setBounds(240,400,340,30);
		p1.add(l4);
		
		t1 = new MyTextField();
		t1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		t1.setForeground(Color.white);
		t1.setOpaque(false);
		t1.setBounds(45,170,340,50);
		((MyTextField) t1).setHint("User name");
		p1.add(t1);
		
		pf = new MyPasswordField();
		pf.setFont(new Font("Tahoma", Font.PLAIN, 20));
		pf.setForeground(Color.white);
		pf.setOpaque(false);
		pf.setBounds(45,250,340,50);
		((MyPasswordField) pf).setHint("Password");
		p1.add(pf);
		
		c1 = new Cursor(Cursor.HAND_CURSOR);
		
		c = new JCheckBox("Show Password");
		c.setFocusPainted(false);
		c.setContentAreaFilled(false);
		c.setCursor(c1);
		c.setForeground(new Color(255, 255, 255));
		c.setFont(new Font("Tahoma",Font.PLAIN,17));
		c.setBorder(null);
		c.setBounds(45,295,340,40);
		p1.add(c);
		c.addActionListener(this);	

        l6=new JLabel();
		l6.setIcon(back);
		l6.setBounds(50, 30, 33, 33);
		l6.addMouseListener(this);
		this.add(l6);
		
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
			
		b2 = new MyButton();
		b2.setText("Sign up");;
		b2.setFocusPainted(false);
		b2.setBounds(45,450,340,40);
		b2.setFont(new Font("Tahoma", Font.BOLD, 20));
		b2.setCursor(c1);
		((MyButton) b2).setRedius(8);
		b2.setBorder(null);
		p1.add(b2);
		b2.addActionListener(this);
		b2.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b2.setBackground(new Color(33,22,16));
                b2.setForeground(new Color(255, 255, 255));
            }
            public void mouseExited(MouseEvent e) {
                b2.setForeground(new Color(33,22,16));
                b2.setBackground(new Color(255, 255, 255));
            }
        }); 

	
	    img = new ImageIcon("meat (4).jpg");
		l = new JLabel(img);
		l.setBounds(-2050,-1600,5496,3744);
		this.add(l);
		
        	
       	this.setVisible(true);	
        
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
		    
			
			if(e.getActionCommand()==b1.getActionCommand()) {
			try {
				FileReader fr=new FileReader("secret.txt");
				BufferedReader br=new BufferedReader(fr);
				String userName=t1.getText().toString();
				String pass=pf.getText().toString();
				String str;
				boolean status=false;
				while((str=br.readLine())!=null) {
					if(str.equals(userName+" "+pass)) {
						this.setVisible(false);
						user u=new user();
						u.show();
						status=true;
						break;
					}
				}
				if(status==false) {
					JOptionPane.showMessageDialog(null,"Please use correct username or password");
				}
			} catch (Exception e1) {
				e1.printStackTrace();
			}
		}
		
		    else if (e.getSource()==b2)
			{
				SignUp su=new SignUp();
				this.setVisible(false);
				su.setVisible(true);
			}
			else if (e.getSource()==l6)
			{
				FoodCover fc=new FoodCover();
				this.setVisible(false);
				fc.setVisible(true);
			}
			if(c.isSelected()) 
			{
			   pf.setEchoChar((char) 0);
		    }
			else 
			{
			   pf.setEchoChar('●');
		    }
		}
}

