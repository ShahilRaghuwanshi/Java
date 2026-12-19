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

public class BinarySearch extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BinarySearch frame = new BinarySearch();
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
	public BinarySearch() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel heading = new JLabel("BINARY SEARCH");
		heading.setForeground(new Color(255, 0, 0));
		heading.setFont(new Font("Tahoma", Font.BOLD, 15));
		heading.setBounds(148, 11, 126, 19);
		contentPane.add(heading);
		
		JLabel label1 = new JLabel("Enter 5 numbers: ");
		label1.setForeground(new Color(0, 0, 0));
		label1.setFont(new Font("Tahoma", Font.BOLD, 14));
		label1.setBounds(35, 63, 125, 17);
		contentPane.add(label1);
		
		JTextArea ta1 = new JTextArea();
		ta1.setBounds(218, 61, 206, 22);
		contentPane.add(ta1);
		
		JLabel label2 = new JLabel("Enter key to search:");
		label2.setFont(new Font("Tahoma", Font.BOLD, 14));
		label2.setBounds(32, 117, 139, 17);
		contentPane.add(label2);
		
		JTextArea ta2 = new JTextArea();
		ta2.setBounds(276, 115, 148, 22);
		contentPane.add(ta2);
		
		JLabel label3 = new JLabel("Result: ");
		label3.setFont(new Font("Tahoma", Font.BOLD, 14));
		label3.setForeground(new Color(0, 0, 0));
		label3.setBounds(35, 171, 52, 17);
		contentPane.add(label3);
		
		JTextArea ta3 = new JTextArea();
		ta3.setBounds(218, 169, 206, 22);
		contentPane.add(ta3);
		
		JButton search = new JButton("BINARY SEARCH");
		search.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//logic for binary search
				String sentence = ta1.getText();
				String key = ta2.getText().trim();
				
				String[] arr = sentence.split(" ");
				String res = "";
				
				int low = 0;
				int high = arr.length - 1;
				
				while(low <= high) 
				{
					int mid = (low + high) / 2;
					
					if(Integer.valueOf(key) == Integer.valueOf(arr[mid])) 
					{
						res = res + mid;
						break;
					}
					else if(Integer.valueOf(key) < Integer.valueOf(arr[mid]))
					{
						high = mid - 1;
					}
					else 
					{
						low = mid + 1;
					}	
				}
				
				if(res.length() > 0) 
				{
					ta3.setText("key found at " + res);
				}
				else 
				{
					ta3.setText("Key not found");
				}
				
			}
		});
		search.setFont(new Font("Tahoma", Font.BOLD, 15));
		search.setBounds(148, 223, 159, 27);
		contentPane.add(search);

	}

}
