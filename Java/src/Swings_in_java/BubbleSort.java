package Swings_in_java;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class BubbleSort extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BubbleSort frame = new BubbleSort();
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
	public BubbleSort() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 128, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel heading = new JLabel("SORTING");
		heading.setBounds(181, 10, 72, 19);
		heading.setFont(new Font("Tahoma", Font.BOLD, 15));
		heading.setForeground(new Color(0, 0, 160));
		contentPane.add(heading);
		
		JLabel label1 = new JLabel("Enter numbers for sorting");
		label1.setForeground(new Color(255, 0, 0));
		label1.setFont(new Font("Tahoma", Font.BOLD, 14));
		label1.setBounds(10, 59, 196, 17);
		contentPane.add(label1);
		
		JTextArea ta1 = new JTextArea();
		ta1.setBounds(216, 57, 208, 22);
		contentPane.add(ta1);
		
		JLabel label2 = new JLabel("Numbers after sorting");
		label2.setFont(new Font("Tahoma", Font.BOLD, 14));
		label2.setForeground(new Color(255, 0, 0));
		label2.setBounds(10, 109, 175, 14);
		contentPane.add(label2);
		
		JTextArea ta2 = new JTextArea();
		ta2.setBounds(216, 106, 208, 22);
		contentPane.add(ta2);
		
		JButton sort = new JButton("Bubble Sort");
		sort.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//logic for sorting 
				String sentence = ta1.getText();
				String[] arr = sentence.split(" ");
				
				String help;
				String result = "";
				
				for(int i = 0; i <= arr.length - 2; i++) 
				{
					for(int j = 0; j <= arr.length - 2 - i; j++)
					{
						if(Integer.valueOf(arr[j]) > Integer.valueOf(arr[j + 1]))
						{
							help = arr[j];
							arr[j] = arr[j + 1];
							arr[j + 1] = help;
						}
 					}
				}
				for(int i = 0; i <= arr.length - 1; i++) 
				{
					result = result + arr[i] + " ";
				}
				ta2.setText(result);
				
			}
		});
		sort.setForeground(new Color(0, 255, 0));
		sort.setFont(new Font("Tahoma", Font.PLAIN, 15));
		sort.setBounds(156, 185, 107, 27);
		contentPane.add(sort);
		
	}
}
