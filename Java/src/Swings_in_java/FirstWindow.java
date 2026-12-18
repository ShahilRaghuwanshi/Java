package Swings_in_java;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FirstWindow extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel Heading;
	private JTextField tfa;
	private JLabel labelb;
	private JTextField tfb;
	private JLabel labelres;
	private JTextField tfr;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FirstWindow frame = new FirstWindow();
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
	public FirstWindow() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		Heading = new JPanel();
		Heading.setBackground(new Color(255, 255, 128));
		Heading.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(Heading);
		Heading.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("CALCULATOR");
		lblNewLabel.setBounds(148, 11, 119, 22);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel.setForeground(new Color(255, 0, 0));
		Heading.add(lblNewLabel);
		
		JLabel labela = new JLabel("A");
		labela.setFont(new Font("Tahoma", Font.BOLD, 15));
		labela.setForeground(new Color(255, 0, 0));
		labela.setBounds(148, 71, 10, 19);
		Heading.add(labela);
		
		tfa = new JTextField();
		tfa.setBounds(202, 70, 86, 20);
		Heading.add(tfa);
		tfa.setColumns(10);
		
		labelb = new JLabel("B");
		labelb.setForeground(new Color(255, 0, 0));
		labelb.setFont(new Font("Tahoma", Font.BOLD, 15));
		labelb.setBounds(148, 102, 10, 19);
		Heading.add(labelb);
		
		tfb = new JTextField();
		tfb.setBounds(202, 101, 86, 20);
		Heading.add(tfb);
		tfb.setColumns(10);
		
		labelres = new JLabel("Result");
		labelres.setForeground(new Color(255, 0, 0));
		labelres.setFont(new Font("Tahoma", Font.BOLD, 15));
		labelres.setBounds(122, 142, 48, 19);
		Heading.add(labelres);
		
		tfr = new JTextField();
		tfr.setBounds(202, 143, 86, 20);
		Heading.add(tfr);
		tfr.setColumns(10);
		
		JButton add = new JButton("Add");
		add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//logic to add
				String data1 = tfa.getText();
				String data2 = tfb.getText();
				
				int val1 = Integer.valueOf(data1);
				int val2 = Integer.valueOf(data2);
				
				int res = val1 + val2;
				
				String result = String.valueOf(res);
				tfr.setText(result);
				
			}
		});
		add.setFont(new Font("Tahoma", Font.BOLD, 15));
		add.setForeground(new Color(255, 0, 255));
		add.setBounds(10, 214, 71, 27);
		Heading.add(add);
		
		JButton sub = new JButton("Sub");
		sub.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//logic for sub
				String data1 = tfa.getText();
				String data2 = tfb.getText();
				
				int val1 = Integer.valueOf(data1);
				int val2 = Integer.valueOf(data2);
				
				int res = val1 - val2;
				
				String result = String.valueOf(res);
				tfr.setText(result);
				
			}
		});
		sub.setFont(new Font("Tahoma", Font.BOLD, 15));
		sub.setForeground(new Color(255, 0, 255));
		sub.setBounds(91, 214, 75, 27);
		Heading.add(sub);
		
		JButton mul = new JButton("Mul");
		mul.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//logic for mul
				String data1 = tfa.getText();
				String data2 = tfb.getText();
				
				int val1 = Integer.valueOf(data1);
				int val2 = Integer.valueOf(data2);
				
				int res = val1 * val2;
				
				String result = String.valueOf(res);
				tfr.setText(result);
				
			}
		});
		mul.setFont(new Font("Tahoma", Font.BOLD, 15));
		mul.setForeground(new Color(255, 0, 255));
		mul.setBounds(176, 214, 72, 27);
		Heading.add(mul);
		
		JButton div = new JButton("Div");
		div.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//logic for div
				String data1 = tfa.getText();
				String data2 = tfb.getText();
				
				float val1 = Float.valueOf(data1);
				float val2 = Float.valueOf(data2);
				
				float res = val1 / val2;
				
				String result = String.valueOf(res);
				tfr.setText(result);
				
			}
		});
		div.setFont(new Font("Tahoma", Font.BOLD, 15));
		div.setForeground(new Color(255, 0, 255));
		div.setBounds(258, 214, 74, 27);
		Heading.add(div);
		
		JButton rem = new JButton("Rem");
		rem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//logic for rem
				
				int val1 = Integer.valueOf(tfa.getText());
				int val2 = Integer.valueOf(tfa.getText());
								
				String result = String.valueOf(val1 / val2);
				tfr.setText(result);
				
			}
		});
		rem.setFont(new Font("Tahoma", Font.BOLD, 15));
		rem.setForeground(new Color(255, 0, 255));
		rem.setBounds(338, 214, 86, 27);
		Heading.add(rem);

	}
}
