package Swings_in_java;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class LinearSearchSwings extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LinearSearchSwings frame = new LinearSearchSwings();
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
	public LinearSearchSwings() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel heading = new JLabel("LINEARSEARCH");
		heading.setForeground(new Color(255, 0, 0));
		heading.setFont(new Font("Tahoma", Font.BOLD, 15));
		heading.setBounds(156, 11, 119, 19);
		contentPane.add(heading);
		
		JLabel label1 = new JLabel("Enter 5 numbers: ");
		label1.setFont(new Font("Tahoma", Font.BOLD, 14));
		label1.setBounds(31, 61, 125, 17);
		contentPane.add(label1);
		
		JTextArea ta1 = new JTextArea();
		ta1.setBounds(201, 59, 199, 22);
		contentPane.add(ta1);
		
		JLabel lable2 = new JLabel("Enter key to search: ");
		lable2.setFont(new Font("Tahoma", Font.BOLD, 14));
		lable2.setBounds(31, 113, 143, 17);
		contentPane.add(lable2);
		
		JTextArea ta2 = new JTextArea();
		ta2.setBounds(238, 111, 162, 22);
		contentPane.add(ta2);
		
		JLabel label3 = new JLabel("Result: ");
		label3.setFont(new Font("Tahoma", Font.BOLD, 14));
		label3.setBounds(31, 172, 52, 17);
		contentPane.add(label3);
		
		JTextArea ta3 = new JTextArea();
		ta3.setBounds(201, 170, 199, 22);
		contentPane.add(ta3);
		
		JButton jb1 = new JButton("Linear Search");
		jb1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//logic for linear search
				String sentence = ta1.getText();
				String key = ta2.getText();
				
				String res = "";
				
				String[] arr = sentence.split(" ");
				for(int i = 0; i < arr.length; i++) 
				{
					if(Integer.valueOf(key) == Integer.valueOf(arr[i])) 
					{
						res = "Search success key at " + i;
					}
				}
				
				if(res.length() > 0) 
				{
					ta3.setText(res);
				}
				else {
					ta3.setText("Key not found");
				}
				
			}
		});
		jb1.setFont(new Font("Tahoma", Font.BOLD, 15));
		jb1.setBounds(154, 223, 137, 27);
		contentPane.add(jb1);

	}
}
