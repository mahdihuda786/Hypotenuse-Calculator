import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HypotenuseCalc extends JFrame implements ActionListener {

	JPanel pan1 = new JPanel();
	JPanel pan2 = new JPanel();
	JPanel pan3 = new JPanel();

	JLabel length1 = new JLabel("Enter length of leg 1 here:", JLabel.RIGHT);
	JLabel length2 = new JLabel("Enter length of leg 2 here:", JLabel.RIGHT);
	JLabel hypLabel = new JLabel("Hypotenuse: ", JLabel.RIGHT);

	JTextField field1 = new JTextField("", 20);
	JTextField field2 = new JTextField("", 20);

	JButton calculateButton = new JButton("Calculate");

	public HypotenuseCalc () {
		setTitle("Hypotenuse Calculator");
		setSize(500,150);
		setResizable(false);

		GridLayout layout1 = new GridLayout(3, 1);
		FlowLayout layout2 = new FlowLayout();

		setLayout(layout1);

		calculateButton.addActionListener(this);

		pan1.setLayout(layout2);
		pan2.setLayout(layout2);
		pan3.setLayout(layout2);

		pan1.add(length1);
		pan1.add(field1);

		pan2.add(length2);
		pan2.add(field2);

		pan3.add(calculateButton);
		pan3.add(hypLabel);


		add(pan1);
		add(pan2);
		add(pan3);

		setVisible(true);
	}

	public void actionPerformed (ActionEvent event) {
		String command = event.getActionCommand();

		if (command.equals("Calculate")) {

			try {
				double side1 = Double.parseDouble(field1.getText());
				double side2 = Double.parseDouble(field2.getText());

				double hyp = (Math.sqrt(Math.pow(side1, 2) + Math.pow(side2, 2)));

				hypLabel.setText("Hypotenuse: " + hyp + " Units");
			}
			catch (Exception e) {
				hypLabel.setText("Invalid Input, Numerical Values Only");
			}
		}
	}

	public static void main (String[] args) {
		HypotenuseCalc frame = new HypotenuseCalc();
	}

}
