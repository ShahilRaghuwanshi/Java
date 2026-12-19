package Swings_in_java;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ReverseString extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ReverseString frame = new ReverseString();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public ReverseString() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel heading = new JLabel("REVERSE STRING");
		heading.setForeground(new Color(255, 0, 0));
		heading.setFont(new Font("Tahoma", Font.BOLD, 15));
		heading.setBounds(154, 11, 133, 19);
		contentPane.add(heading);
		
		JLabel label1 = new JLabel("Enter a String:");
		label1.setForeground(new Color(255, 0, 0));
		label1.setFont(new Font("Tahoma", Font.BOLD, 14));
		label1.setBounds(53, 58, 115, 17);
		contentPane.add(label1);
		
		JLabel label2 = new JLabel("Reversed String:");
		label2.setForeground(new Color(255, 0, 0));
		label2.setFont(new Font("Tahoma", Font.BOLD, 14));
		label2.setBounds(53, 176, 125, 17);
		contentPane.add(label2);
		
		JTextArea ta1 = new JTextArea();
		ta1.setBounds(227, 53, 197, 22);
		contentPane.add(ta1);
		
		JTextArea ta2 = new JTextArea();
		ta2.setBounds(227, 173, 197, 22);
		contentPane.add(ta2);
		
		JButton reverse = new JButton("Reverse String");
		reverse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//logic for reverse a string
				String s = ta1.getText();
				String s1 = "";
				for(int i = s.length() - 1; i >= 0; i--) {
					s1 = s1 + s.charAt(i); 
				}
				
				ta2.setText(s1);
			}
		});
		reverse.setFont(new Font("Tahoma", Font.BOLD, 15));
		reverse.setBounds(142, 110, 145, 27);
		contentPane.add(reverse);

	}
}
