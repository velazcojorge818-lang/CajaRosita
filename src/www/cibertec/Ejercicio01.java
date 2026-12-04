package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;

public class Ejercicio01 {

	private JFrame frmMochilaByLuis;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JComboBox comboBox;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio01 window = new Ejercicio01();
					window.frmMochilaByLuis.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio01() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmMochilaByLuis = new JFrame();
		frmMochilaByLuis.setTitle("Mochila by Luis Velazco");
		frmMochilaByLuis.setBounds(100, 100, 450, 300);
		frmMochilaByLuis.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMochilaByLuis.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Modelo");
		lblNewLabel.setBounds(10, 11, 46, 14);
		frmMochilaByLuis.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 36, 65, 14);
		frmMochilaByLuis.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Sherman", "Faguo", "Aldo", "Suburban"}));
		comboBox.setBounds(96, 7, 134, 22);
		frmMochilaByLuis.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(96, 33, 134, 20);
		frmMochilaByLuis.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.setBounds(335, 7, 89, 23);
		frmMochilaByLuis.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Eliminar");
		btnNewButton_1.setBounds(335, 32, 89, 23);
		frmMochilaByLuis.getContentPane().add(btnNewButton_1);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 70, 414, 161);
		frmMochilaByLuis.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}
}
