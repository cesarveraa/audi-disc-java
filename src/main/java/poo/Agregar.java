package poo;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Agregar extends JFrame {

	private JPanel contentPane;
	private JTextField textFieldProducto;
	private JTextField textFieldCantidad;
	private JTextField textFieldPC;
	private JTextField textFieldPV;
	private JButton btnGuardarCerrar;

	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the frame.
	 */
	public Agregar() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 657, 436);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNombreProducto = new JLabel("Producto:");
		lblNombreProducto.setFont(new Font(Font.SERIF, Font.PLAIN, 20));
		lblNombreProducto.setBounds(49, 68, 83, 24);
		contentPane.add(lblNombreProducto);
		
		JLabel lblCantidad = new JLabel("Cantidad:");
		lblCantidad.setFont(new Font(Font.SERIF, Font.PLAIN, 20));
		lblCantidad.setBounds(49, 135, 106, 24);
		contentPane.add(lblCantidad);
		
		JLabel lblPrecioCompra = new JLabel("Precio compra:");
		lblPrecioCompra.setFont(new Font(Font.SERIF, Font.PLAIN, 20));
		lblPrecioCompra.setBounds(49, 197, 172, 24);
		contentPane.add(lblPrecioCompra);
		
		JLabel lblPrecioVenta = new JLabel("Precio venta:");
		lblPrecioVenta.setFont(new Font(Font.SERIF, Font.PLAIN, 20));
		lblPrecioVenta.setBounds(49, 270, 122, 24);
		contentPane.add(lblPrecioVenta);
		
		JLabel lblTitulo = new JLabel("Agregar Producto");
		lblTitulo.setFont(new Font(Font.SERIF, Font.BOLD, 23));
		lblTitulo.setBounds(62, 10, 202, 33);
		contentPane.add(lblTitulo);
		
		textFieldProducto = new JTextField();
		textFieldProducto.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldProducto.setBounds(193, 68, 356, 24);
		contentPane.add(textFieldProducto);
		textFieldProducto.setColumns(10);
		
		textFieldCantidad = new JTextField();
		textFieldCantidad.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldCantidad.setColumns(10);
		textFieldCantidad.setBounds(193, 135, 356, 24);
		contentPane.add(textFieldCantidad);
		
		textFieldPC = new JTextField();
		textFieldPC.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldPC.setColumns(10);
		textFieldPC.setBounds(193, 197, 356, 24);
		contentPane.add(textFieldPC);
		
		textFieldPV = new JTextField();
		textFieldPV.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldPV.setColumns(10);
		textFieldPV.setBounds(193, 270, 356, 24);
		contentPane.add(textFieldPV);
		
		btnGuardarCerrar = new JButton("Guardar y Cerrar");
		btnGuardarCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				boolean f=true;
				 String inputString = textFieldPC.getText(); // Por ejemplo, aquí tienes la cadena que causa la excepción
				    if(inputString.contains(",")) {
				    	inputString = inputString.replace(",", ".");
				    }
				    double number1 = Double.parseDouble(inputString);
				    String inputString2 = textFieldPV.getText(); // Por ejemplo, aquí tienes la cadena que causa la excepción
				    if(inputString2.contains(",")) {
				    	 inputString2 = inputString2.replace(",", ".");
				    } 
				    double number2 = Double.parseDouble(inputString2);
				    // El resto de tu lógica con 'number' si no se produce una excepción
				
				Producto pr=new Producto(textFieldProducto.getText(),Integer.parseInt(textFieldCantidad.getText()),number1,number2,true);
				for(Producto d:Main.inv) {
					if(d.isEstado()) {
						if(d.getNombre().equals(pr.getNombre())) {
							f=false;
						}
					}
					
				}
				if(f) {
					Main.agregar(pr);
					Inventario.tabla();
					dispose();
				}else {
					JOptionPane.showMessageDialog(null, "Nombre repetido");
				}
				
			
			}
		});
		btnGuardarCerrar.setFont(new Font(Font.SERIF, Font.BOLD, 19));
		btnGuardarCerrar.setBounds(417, 364, 210, 21);
		contentPane.add(btnGuardarCerrar);
		
		JButton btnLimpiar = new JButton("Limpiar");
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textFieldCantidad.setText("");
				textFieldProducto.setText("");
				textFieldPC.setText("");
				textFieldPV.setText("");
			}
		});
		btnLimpiar.setFont(new Font(Font.SERIF, Font.BOLD, 19));
		btnLimpiar.setBounds(137, 364, 111, 21);
		contentPane.add(btnLimpiar);
		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				boolean f=true;
			
				    // Código que genera el error
				    String inputString = textFieldPC.getText(); // Por ejemplo, aquí tienes la cadena que causa la excepción
				    if(inputString.contains(",")) {
				    	inputString = inputString.replace(",", ".");
				    }
				    double number1 = Double.parseDouble(inputString);
				    String inputString2 = textFieldPV.getText(); // Por ejemplo, aquí tienes la cadena que causa la excepción
				    if(inputString2.contains(",")) {
				    	 inputString2 = inputString2.replace(",", ".");
				    } 
				    double number2 = Double.parseDouble(inputString2);
				    // El resto de tu lógica con 'number' si no se produce una excepción
				
				Producto pr=new Producto(textFieldProducto.getText(),Integer.parseInt(textFieldCantidad.getText()),number1,number2,true);
				for(Producto d:Main.inv) {
					if(d.isEstado()) {
						if(d.getNombre().equals(pr.getNombre())) {
							f=false;
						}
					}
					
				}
				if(f) {
					Main.agregar(pr);
					textFieldCantidad.setText("");
					textFieldProducto.setText("");
					textFieldPC.setText("");
					textFieldPV.setText("");
					Inventario.tabla();
				}else {
					JOptionPane.showMessageDialog(null, "Nombre repetido");
				}
				
			}
		});
		btnGuardar.setFont(new Font(Font.SERIF, Font.BOLD, 19));
		btnGuardar.setBounds(279, 364, 111, 21);
		contentPane.add(btnGuardar);
	}

}
