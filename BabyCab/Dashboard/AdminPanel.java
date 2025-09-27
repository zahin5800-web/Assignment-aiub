package Dashboard;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.*;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Font;
import javax.swing.*;
import java.awt.event.*;

import Login.*;
import Data.*;

public class AdminPanel extends JFrame implements MouseListener, ActionListener{
	private JPanel panel;
	private JLabel top,background;
	private JButton exit,back,userData,adminPass;
	private Font exitFont,backFont,userDataFont,adminPassFont,topFont;
	private Color fontClr;
	private ImageIcon img;
	private Cursor cursor;
	
	
	public AdminPanel(){
		super("Admin Panel");
		super.setBounds(250,90,900,600);
		super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		panel = new JPanel();
		panel.setLayout(null);
		
		img = new ImageIcon("Image/adminPanel.jpg");
		background = new JLabel(img);
		background.setBounds(0,0,900,600);
		
		panel.add(background);
		
		cursor = new Cursor(Cursor.HAND_CURSOR);
		
		
		top = new JLabel("Admin Panel ");
		top.setBounds(300,300,350,60);
		topFont= new Font("Forte",Font.BOLD,50);
		top.setFont(topFont);
		fontClr = new Color(0,0,0);
		top.setForeground(fontClr);
		panel.add(top);
		background.add(top);
		
		
		exit = new JButton("Exit");
		exit.setBounds(740,490,100,50);
		fontClr = new Color(0,0,0);
		exit.setForeground(fontClr);
		exitFont = new Font("Cambria",Font.BOLD,20);
		exit.setFont(exitFont);
		exit.setContentAreaFilled(false);
        exit.setBorderPainted(false);
		exit.addActionListener(this);
		exit.setCursor(cursor);
		panel.add(exit);
		background.add(exit);
		
		back = new JButton("Back");
		back.setBounds(20,490,100,50);
		fontClr = new Color(0,0,0);
		back.setForeground(fontClr);
		backFont = new Font("Cambria",Font.BOLD,20);
		back.setFont(backFont);
		back.setContentAreaFilled(false);
        back.setBorderPainted(false);
		back.addActionListener(this);
		back.setCursor(cursor);
		panel.add(back);
		background.add(back);
		
		adminPass = new JButton("Admin Password");
		adminPass.setBounds(150,410,190,40);
		fontClr = new Color(0,0,0);
		adminPass.setForeground(fontClr);
		adminPassFont = new Font("Cambria",Font.BOLD,20);
		adminPass.setFont(adminPassFont);
		adminPass.addActionListener(this);
		adminPass.setCursor(cursor);
		panel.add(adminPass);
		background.add(adminPass);
		
		userData = new JButton("User Data");
		userData.setBounds(560,410,190,40);
		fontClr = new Color(0,0,0);
		userData.setForeground(fontClr);
		userDataFont = new Font("Cambria",Font.BOLD,20);
		userData.setFont(userDataFont);
		userData.addActionListener(this);
		userData.setCursor(cursor);
		panel.add(userData);
		background.add(userData);
		
		
		
		
		
		
		super.add(panel);
		
		
	}
	
	public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me){}
	public void mouseExited(MouseEvent me){}
	public void actionPerformed(ActionEvent ae){
		if(ae.getSource() == exit){
			System.exit(0);
		}
		else if(ae.getSource() == back){
		
			AdminLogin a1 =new AdminLogin();
			a1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource() == userData){
		
			UserData obj1 = new UserData();
			obj1.setVisible(true);
			this.setVisible(false);
		}
		else if(ae.getSource() == adminPass){
		
			JOptionPane.showMessageDialog(this,"UserName & Password : admin ");
		}
	}

}