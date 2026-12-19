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

public class ReverseWordsOfSentence extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ReverseWordsOfSentence frame = new ReverseWordsOfSentence();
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
	public ReverseWordsOfSentence() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 128, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel heading = new JLabel("Reverse Words Of Sentence");
		heading.setForeground(new Color(255, 0, 0));
		heading.setFont(new Font("Tahoma", Font.BOLD, 15));
		heading.setBounds(112, 11, 223, 19);
		contentPane.add(heading);
		
		JLabel label1 = new JLabel("Enter a sentence:");
		label1.setFont(new Font("Tahoma", Font.BOLD, 14));
		label1.setBounds(26, 69, 137, 17);
		contentPane.add(label1);
		
		JTextArea ta1 = new JTextArea();
		ta1.setBounds(209, 67, 215, 22);
		contentPane.add(ta1);
		
		JLabel label2 = new JLabel("Reversed Sentence:");
		label2.setFont(new Font("Tahoma", Font.BOLD, 14));
		label2.setBounds(26, 209, 153, 17);
		contentPane.add(label2);
		
		JTextArea ta2 = new JTextArea();
		ta2.setBounds(209, 207, 215, 22);
		contentPane.add(ta2);
		
		JButton reverse = new JButton("Reverse Sentence");
		reverse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//logic for reverse sentence
				String sentence = ta1.getText().trim();
				String[] arr = sentence.split(" ");
				String revword = "";
				for(int i = 0; i < arr.length; i++)
				{
					for(int j = arr[i].length() - 1; j >= 0; j--) 
					{
						revword += arr[i].charAt(j); 
					}
					revword += " ";
				}
				
				ta2.setText(revword.trim());
			}
		});
		reverse.setFont(new Font("Tahoma", Font.BOLD, 15));
		reverse.setBounds(131, 137, 177, 27);
		contentPane.add(reverse);

	}

}
