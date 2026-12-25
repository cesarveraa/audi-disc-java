package poo;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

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
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDate;
import java.time.LocalTime;
import java.awt.event.ActionEvent;

public class SeleccionarProducto extends JFrame {

	private JPanel contentPane;
	private JTextField textFieldProducto;
	private JTextField textFieldCantidad;
	private JTextField textFieldPC;
	private JButton btnGuardarCerrar;
	private JTextField textFieldCa;
	private static Producto pr;
	private static boolean f;
	private static Producto prd;
	private JTextField textFieldCompra;
	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the frame.
	 * @wbp.parser.constructor
	 */
	public SeleccionarProducto(Producto p,boolean f) {
		this.f=f;
		InventarioVenta.d=true;
		pr=p;
		double D=0;
		D=p.getPrecioCompra();
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 660, 420);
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
		
		JLabel lblPrecioCompra = new JLabel("Precio Vendido:");
		lblPrecioCompra.setFont(new Font(Font.SERIF, Font.PLAIN, 20));
		lblPrecioCompra.setBounds(49, 197, 172, 24);
		contentPane.add(lblPrecioCompra);
		
		JLabel lblTitulo = new JLabel("Agregar Producto");
		lblTitulo.setFont(new Font(Font.SERIF, Font.BOLD, 23));
		lblTitulo.setBounds(62, 10, 202, 33);
		contentPane.add(lblTitulo);
		
		textFieldProducto = new JTextField();
		textFieldProducto.setEditable(false);
		textFieldProducto.setText(pr.getNombre());
		textFieldProducto.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldProducto.setBounds(193, 68, 390, 24);
		contentPane.add(textFieldProducto);
		textFieldProducto.setColumns(10);
		
		textFieldCantidad = new JTextField();
		textFieldCantidad.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldCantidad.setColumns(10);
		textFieldCantidad.setBounds(193, 135, 106, 24);
		textFieldCantidad.setText("1");
		contentPane.add(textFieldCantidad);
		
		textFieldPC = new JTextField();
		textFieldPC.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldPC.setColumns(10);
		textFieldPC.setBounds(193, 197, 390, 24);
		textFieldPC.setText(pr.getPrecioVenta()+"");
		contentPane.add(textFieldPC);
		
		btnGuardarCerrar = new JButton("Venta");
		btnGuardarCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				boolean f=true;
				int c=Integer.parseInt(textFieldCa.getText());
				int ca=Integer.parseInt(textFieldCantidad.getText());
				if(c>=ca) {
					System.out.println("sdfadfasd "+ SeleccionarProducto.f);
					if(SeleccionarProducto.f) {
						System.out.println("dsfadfasdf252");
						Ventas.prod.clear();
						ProductoVendido pr2=new ProductoVendido(textFieldProducto.getText(),Integer.parseInt(textFieldCantidad.getText()),Double.parseDouble(pr.getPrecioCompra()+""),Double.parseDouble(pr.getPrecioVenta()+""));
						pr2.venta(Double.parseDouble(textFieldPC.getText()));
						
						Ventas.prod.add(pr2);
						LocalDate hoy=LocalDate.now();
		       			 LocalTime hora=LocalTime.now();
		       			 double total=Ventas.prod.get(0).getPrecioVendido()*Ventas.prod.get(0).getCantidad(),recibido=Ventas.prod.get(0).getPrecioVendido()*Ventas.prod.get(0).getCantidad();
		       			 Venta v=new Venta(Ventas.prod, total,recibido,"Efectivo",hoy,hora,true);
		       			 Main.registrarVenta(v);
		       			 Ventas.tabla();
		       			 //Ventas.prod.clear();
		       			InventarioVenta.d=true;
						dispose();
					}else {
						System.out.println("Sdfadfsfd23r");
						ProductoVendido pr2=new ProductoVendido(textFieldProducto.getText(),Integer.parseInt(textFieldCantidad.getText()),Double.parseDouble(pr.getPrecioCompra()+""),Double.parseDouble(pr.getPrecioVenta()+""));
						pr2.venta(Double.parseDouble(textFieldPC.getText()));
						RVenta.prod.add(pr2);
						//Ventas.prod.add(pr2);
						RVenta.tabla();
						 //Ventas.prod.clear();
						InventarioVenta.d=true;
						dispose();
					}
				}else {
					JOptionPane.showMessageDialog(null, "No puede seleccionar mas producto de los disponibles");
				}
			
			}
		});
		btnGuardarCerrar.setFont(new Font(Font.SERIF, Font.BOLD, 19));
		btnGuardarCerrar.setBounds(426, 352, 210, 21);
		contentPane.add(btnGuardarCerrar);
		
		JLabel lblCantidad_1 = new JLabel("Cantidad Inventario:");
		lblCantidad_1.setFont(new Font(Font.SERIF, Font.PLAIN, 20));
		lblCantidad_1.setBounds(309, 135, 172, 24);
		contentPane.add(lblCantidad_1);
		
		textFieldCa = new JTextField();
		textFieldCa.setEditable(false);
		textFieldCa.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldCa.setColumns(10);
		textFieldCa.setText(pr.getCantidad()+"");
		textFieldCa.setBounds(477, 135, 106, 24);
		contentPane.add(textFieldCa);
		
		JLabel lblPrecioCompra_2 = new JLabel("Precio Compra");
		lblPrecioCompra_2.setFont(new Font(Font.SERIF, Font.PLAIN, 20));
		lblPrecioCompra_2.setBounds(49, 258, 172, 24);
		contentPane.add(lblPrecioCompra_2);
		
		textFieldCompra = new JTextField();
		textFieldCompra.setText(D+"");
		
		textFieldCompra.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldCompra.setEditable(false);
		textFieldCompra.setColumns(10);
		textFieldCompra.setBounds(193, 258, 390, 24);
		contentPane.add(textFieldCompra);
		addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                // Acciones a realizar cuando la ventana se cierre
            	InventarioVenta.d=true;
            }
        });
	}
	public SeleccionarProducto(String d, int cantidad, double precioVendido,boolean f) {
		this.f=f;
		 prd=null;
		 double D=0;
		for(Producto i:Main.inv) {
			if(i.getNombre().equals(d)) {
				prd=i;
				D=i.getPrecioCompra();
			}
		}
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 660, 420);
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
		
		JLabel lblPrecioCompra = new JLabel("Precio Vendido:");
		lblPrecioCompra.setFont(new Font(Font.SERIF, Font.PLAIN, 20));
		lblPrecioCompra.setBounds(49, 197, 172, 24);
		contentPane.add(lblPrecioCompra);
		
		JLabel lblTitulo = new JLabel("Agregar Producto");
		lblTitulo.setFont(new Font(Font.SERIF, Font.BOLD, 23));
		lblTitulo.setBounds(62, 10, 202, 33);
		contentPane.add(lblTitulo);
		
		textFieldProducto = new JTextField();
		textFieldProducto.setEditable(false);
		textFieldProducto.setText(prd.getNombre());
		textFieldProducto.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldProducto.setBounds(193, 68, 390, 24);
		contentPane.add(textFieldProducto);
		textFieldProducto.setColumns(10);
		
		textFieldCantidad = new JTextField();
		textFieldCantidad.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldCantidad.setColumns(10);
		textFieldCantidad.setBounds(193, 135, 106, 24);
		textFieldCantidad.setText("1");
		contentPane.add(textFieldCantidad);
		
		textFieldPC = new JTextField();
		textFieldPC.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldPC.setColumns(10);
		textFieldPC.setBounds(193, 197, 390, 24);
		textFieldPC.setText(prd.getPrecioVenta()+"");
		contentPane.add(textFieldPC);
		textFieldProducto.setText(prd.getNombre());
		textFieldCantidad.setText(cantidad+"");
		
		textFieldPC.setText(precioVendido+"");
		btnGuardarCerrar = new JButton("Venta");
		btnGuardarCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				boolean f=true;
				int c=Integer.parseInt(textFieldCa.getText());
				int ca=Integer.parseInt(textFieldCantidad.getText());
				if(c>=ca) {
					System.out.println("sdfadfasd "+ SeleccionarProducto.f);
					
						System.out.println("Sdfadfsfd23r");
						ProductoVendido pr2=new ProductoVendido(textFieldProducto.getText(),Integer.parseInt(textFieldCantidad.getText()),Double.parseDouble(prd.getPrecioCompra()+""),Double.parseDouble(prd.getPrecioVenta()+""));
						pr2.venta(Double.parseDouble(textFieldPC.getText()));
						
						//Ventas.prod.add(pr2);
						
						 //Ventas.prod.clear();
						 ProductoVendido ord=null;
			            	for(ProductoVendido i:RVenta.prod) {
			            	   if(i.getNombre().equals(d)) {
			            		  ord=i;
			            	   }
			               }
			            	InventarioVenta.d=true;
			               RVenta.prod.remove(ord);
			               RVenta.prod.add(pr2);
						RVenta.tabla();
						dispose();
						
					
				}else {
					JOptionPane.showMessageDialog(null, "No puede seleccionar mas producto de los disponibles");
				}
			
			}
		});
		btnGuardarCerrar.setFont(new Font(Font.SERIF, Font.BOLD, 19));
		btnGuardarCerrar.setBounds(426, 352, 210, 21);
		contentPane.add(btnGuardarCerrar);
		
		JLabel lblCantidad_1 = new JLabel("Cantidad Inventario:");
		lblCantidad_1.setFont(new Font(Font.SERIF, Font.PLAIN, 20));
		lblCantidad_1.setBounds(309, 135, 172, 24);
		contentPane.add(lblCantidad_1);
		
		textFieldCa = new JTextField();
		textFieldCa.setEditable(false);
		textFieldCa.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldCa.setColumns(10);
		textFieldCa.setText(prd.getCantidad()+"");
		textFieldCa.setBounds(477, 135, 106, 24);
		textFieldCa.setText(prd.getCantidad()+"");
		contentPane.add(textFieldCa);
		JLabel lblPrecioCompra_2 = new JLabel("Precio Compra");
		lblPrecioCompra_2.setFont(new Font(Font.SERIF, Font.PLAIN, 20));
		lblPrecioCompra_2.setBounds(49, 258, 172, 24);
		contentPane.add(lblPrecioCompra_2);
		
		textFieldCompra = new JTextField();
		textFieldCompra.setText(D+"");
	
		textFieldCompra.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		textFieldCompra.setEditable(false);
		textFieldCompra.setColumns(10);
		textFieldCompra.setBounds(193, 258, 390, 24);
		contentPane.add(textFieldCompra);
		addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                // Acciones a realizar cuando la ventana se cierre
            	InventarioVenta.d=true;
            }
        });
	}
}