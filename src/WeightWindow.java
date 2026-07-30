import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Font;
import java.awt.Window;

import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;import java.util.ArrayList;
import java.awt.event.ActionEvent;

public class WeightWindow extends JFrame {

	JPanel contentPane;
	public static JTextField weightofeachbag;
	public static char[] weight;
	
	public static ArrayList<Integer> weights = new ArrayList<Integer>();

	public WeightWindow() {


		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 340, 214);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(105, 105, 105));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Please Enter Weight in Kg's");
		lblNewLabel.setBounds(10, 46, 187, 24);
		lblNewLabel.setBackground(new Color(128, 128, 128));
		lblNewLabel.setForeground(new Color(0, 0, 0));
		lblNewLabel.setFont(new Font("Segoe UI Symbol", Font.BOLD, 14));
		contentPane.add(lblNewLabel);

		JButton btnEnter = new JButton("Save");
		btnEnter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!(weightofeachbag.getText().matches("(\\d*\\.?\\d+)\\s?(\\w+)"))
						|| (weightofeachbag.getText() == null) 
						|| weightofeachbag.getText().isEmpty()
						|| weightofeachbag.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Please Enter Correct Weight","Error", JOptionPane.ERROR_MESSAGE);
				}
				else
				{
					weights.add(Integer.parseInt(weightofeachbag.getText()));
					JOptionPane.showMessageDialog(null, "Thankyou, Please Enter Weight of next Bag if applicable");
//					char[] weight= weightofeachbag.getText().toCharArray();
					WeightWindow.super.dispose();
					dispose();
				}
				
			}

		});



		btnEnter.setForeground(new Color(128, 0, 128));
		btnEnter.setBackground(new Color(128, 0, 255));
		btnEnter.setBounds(230, 144, 73, 20);
		contentPane.add(btnEnter);

		weightofeachbag = new JTextField();
		weightofeachbag.setBounds(195, 37, 86, 46);
		contentPane.add(weightofeachbag);
		weightofeachbag.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("KG");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1.setBounds(291, 37, 42, 43);
		contentPane.add(lblNewLabel_1);
	}
}
