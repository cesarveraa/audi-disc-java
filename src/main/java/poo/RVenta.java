package poo;

import java.awt.EventQueue;

import javax.swing.ComboBoxEditor;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.IllegalFormatCodePointException;

import javax.swing.JTextField;
import javax.swing.JComboBox;

public class RVenta extends JFrame {

	
	private static JTextField textFieldTotal = new JTextField();
	static ArrayList<ProductoVendido> prod=new ArrayList<>();
	private static JTextField textFieldRecibido= new JTextField();
	private static JTextField textFieldCambio= new JTextField();
	private static JTextField textFieldUtilidad= new JTextField();
	private static double total=0,recibido=0,cambio=0,utilidad=0;
	private static Venta venta;
	private static  JTable table_1 = new JTable();
	public static DecimalFormat formato = new DecimalFormat("#.##"); // Delimita a dos decimales (#.##)
    public static String resultado ;
	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the frame.
	 */
public RVenta(Venta v) {
	//venta=v;
		this.prod=v.getProd();
		
		
        
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 1102, 747);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
	JPanel contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(31, 147, 1034, 407);
		contentPane.add(scrollPane);

			
			table_1.setFillsViewportHeight(true);
			table_1.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
			scrollPane.setViewportView(table_1);
		JComboBox<String> comboBox = new JComboBox<>();
		
        textFieldTotal.setEditable(false);
        textFieldTotal.setBounds(164, 576, 122, 19);
        contentPane.add(textFieldTotal);
        textFieldTotal.setColumns(10);
        
        JLabel lblTotal = new JLabel("Total:");
        lblTotal.setFont(new Font(Font.SERIF, Font.BOLD, 20));
        lblTotal.setBounds(31, 576, 58, 14);
        contentPane.add(lblTotal);
        
        JLabel lblRecibido = new JLabel("Recibido:");
        lblRecibido.setFont(new Font(Font.SERIF, Font.BOLD, 20));
        lblRecibido.setBounds(31, 617, 82, 13);
        contentPane.add(lblRecibido);
        
        
        textFieldRecibido.setColumns(10);
        textFieldRecibido.setBounds(164, 616, 122, 19);
        contentPane.add(textFieldRecibido);
        
        JLabel lblCambio = new JLabel("Cambio:");
        lblCambio.setFont(new Font(Font.SERIF, Font.BOLD, 20));
        lblCambio.setBounds(31, 660, 82, 13);
        contentPane.add(lblCambio);
        
       
        textFieldCambio.setEditable(false);
        textFieldCambio.setColumns(10);
        textFieldCambio.setBounds(164, 659, 122, 19);
        contentPane.add(textFieldCambio);
        resultado= formato.format(v.getTotalPagado()-v.getTotalCancelado());
        textFieldCambio.setText(resultado);
        resultado= formato.format(v.getTotalCancelado());
		textFieldRecibido.setText(resultado);
		resultado= formato.format(v.getTotalPagado());
		textFieldTotal.setText(resultado);
		resultado= formato.format(v.getUtilidad());
		textFieldUtilidad.setText(resultado);
        // Añadir opciones al JComboBox
        comboBox.addItem("Efectivo");
        comboBox.addItem("Qr");
        comboBox.addItem("Transferencia");

        // Establecer un valor predeterminado seleccionado
        comboBox.setSelectedItem("Efectivo");
        comboBox.setBounds(554, 575, 209, 21);
        contentPane.add(comboBox);
		JLabel lblRealizarVenta = new JLabel("Realizar Venta");
		lblRealizarVenta.setFont(new Font(Font.SERIF, Font.BOLD, 25));
		lblRealizarVenta.setBounds(31, 42, 285, 30);
		contentPane.add(lblRealizarVenta);
		 JButton btnAgregar = new JButton("Añandir");
	        btnAgregar.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		InventarioVenta inv=new InventarioVenta(false);
	        		inv.setVisible(true);
	        		
	        	}
	        });
	        btnAgregar.setFont(new Font(Font.SERIF, Font.BOLD, 20));
	        btnAgregar.setBounds(942, 51, 111, 21);
	        contentPane.add(btnAgregar);
	        
	        JButton btnFinalizar = new JButton("Finalizar");
	        btnFinalizar.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		if(textFieldRecibido.getText().equals("")||textFieldRecibido.getText().equals(null)) {
	        			JOptionPane.showMessageDialog(null, "Debe introducir el monto de dinero recibido");
	        		}else {
	        		double  recibido1= Double.parseDouble(textFieldRecibido.getText());
	        		
	        		double total1=Double.parseDouble(textFieldTotal.getText());
	        		 if(recibido1!=0) {
	        			if(recibido1>=total1) {
	        				if(textFieldRecibido.getText().length()==0) {
			        			recibido=0;
			        			System.out.println("rventa "+textFieldRecibido.getText());
			        			System.out.println("Rventa dfadfasd 1");
			        		}else {
			        			String numeroConPunto = textFieldRecibido.getText().replace(",", ".");
			        			recibido=Double.parseDouble(numeroConPunto);
			        			System.out.println("Rventa dfadfasd 2");
			        		}
			        		
		    	        	cambio=recibido-Double.parseDouble(textFieldTotal.getText());
		    	        	resultado= formato.format(cambio);
		    	        	textFieldCambio.setText(resultado+"");
		        			 LocalDate hoy=v.getFecha();
		        			 LocalTime hora=v.getHora();
		        			 Venta ve=new Venta(prod, total,recibido,(String) comboBox.getSelectedItem(),hoy,hora,true);
		        			 for(ProductoVendido  j: v.getProd()) {
		        				 System.out.println("VEnta anterior: ");
		        				 System.out.println("Ca: "+j.getCantidad());
		        			 }
		        			 for(ProductoVendido  j: prod) {
		        				 System.out.println("VEnta actualizada: ");
		        				 System.out.println("Ca: "+j.getCantidad());
		        			 }
		        			 try {
								Main.registraVentaAct(ve,v);
							} catch (SQLException e1) {
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}
		        			
		        			 dispose();
	        			}
	        		 }
	        	}
	        	}
	        });
	        
	        btnFinalizar.setFont(new Font(Font.SERIF, Font.BOLD, 20));
	        btnFinalizar.setBounds(931, 652, 122, 21);
	        contentPane.add(btnFinalizar);
	        KeyListener keyListener = new KeyAdapter() {
	            public void keyPressed(KeyEvent e) {
	            	if (e.getKeyCode() == KeyEvent.VK_ENTER) {
	                    // Realizar la acción deseada aquí
	                	//System.out.println("dfadfasd");
	            		if(textFieldRecibido.getText().length()==0) {
		        			recibido=0;
		        			System.out.println("rventa "+textFieldRecibido.getText());
		        			System.out.println("Rventa dfadfasd 1");
		        		}else {
		        			String numeroConPunto = textFieldRecibido.getText().replace(",", ".");
		        			recibido=Double.parseDouble(numeroConPunto);
		        			System.out.println("Rventa dfadfasd 2");
		        		}
		        		
	    	        	cambio=recibido-Double.parseDouble(textFieldTotal.getText());
	    	        	resultado= formato.format(cambio);
	    	        	textFieldCambio.setText(resultado+"");
	    	        	
	    	        	
	            	}
	            }
	        };
	       
	        textFieldRecibido.addKeyListener(keyListener);
	        JLabel lblMetodoDePago = new JLabel("Metodo de pago:");
	        lblMetodoDePago.setFont(new Font(Font.SERIF, Font.BOLD, 20));
	        lblMetodoDePago.setBounds(395, 568, 177, 30);
	        contentPane.add(lblMetodoDePago);
	        
	        JButton btnImprimir = new JButton("Imprimir");
	        btnImprimir.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		
	        		 Document document = new Document();
	        		 String[] columnNames = {"Producto", "Cantidad", "Precio Venta","Precio Vendido","Utilidad"};
	        		 double ut=0;
	        			if(textFieldRecibido.getText().length()==0) {
		        			recibido=0;
		        			System.out.println("rventa "+textFieldRecibido.getText());
		        			System.out.println("Rventa dfadfasd 1");
		        		}else {
		        			String numeroConPunto = textFieldRecibido.getText().replace(",", ".");
		        			recibido=Double.parseDouble(numeroConPunto);
		        			System.out.println("Rventa dfadfasd 2");
		        		}
		        		
	    	        	cambio=recibido-Double.parseDouble(textFieldTotal.getText());
	    	        	resultado= formato.format(cambio);
	    	        	textFieldCambio.setText(resultado+"");
	        	        try {
	        	            // Crear el archivo de salida
	        	            FileOutputStream fos = null;
	        	           
	    					int ic=0;
	    					 String nombreArchivo = "Venta"+ic+".pdf";

	    				        // Verificar si el archivo ya existe
	    						File archivo = new File(nombreArchivo);;
	    				        while (archivo.exists()) {
	    				        	nombreArchivo = "Venta"+ic+".pdf";
	    				        archivo= new File(nombreArchivo);
	    				        ic++;
	    				        }
	         	           
	    													
	         	           fos = new FileOutputStream(nombreArchivo);
	        	            // Crear el escritor RTF
	        	            PdfWriter.getInstance(document, fos);

	        	            // Abrir el documento
	        	            document.open();

	        	            // Crear la tabla y establecer las columnas
	        	          
	        	            com.itextpdf.text.pdf.PdfPTable table = new com.itextpdf.text.pdf.PdfPTable(5);

	        	            
	        	            // Agregar los encabezados de columna a la tabla
	        	            for (int i = 0; i < 5; i++) {
	        	            	table.addCell(columnNames[i]);
	        	            }
	        	            ut=0;
	        	            // Agregar los datos de la tabla a la tabla PDF
	        	            for (int row = 0; row < prod.size(); row++) {
	        	                
	        	                    table.addCell(prod.get(row).getNombre());
	        	                    table.addCell(prod.get(row).getCantidad()+"");
	        	                    table.addCell(prod.get(row).getPrecioCompra()+"");
	        	                    table.addCell(prod.get(row).getPrecioVendido()+"");
	        	                    table.addCell(prod.get(row).getUtilidad()+"");
	        	                    ut=ut+prod.get(row).getUtilidad()*prod.get(row).getCantidad();
	        	                
	        	            }
	        	            document.add(new Paragraph("Datos de Venta: \nFecha: "+LocalDate.now()+"\nHora: "+LocalTime.now()+"\n"));
	        	            // Agregar la tabla al documento
	        	            document.add(table);
	        	            document.add(new Paragraph("Total: "+total+"\nRecibido: "+recibido+"\nCambio: "+cambio+"\nTotal utilidad: "+ut));
	        	            
	        	            
	        	            // Cerrar el documento
	        	            document.close();

	        	          //  System.out.println("La tabla se ha exportado correctamente como documento Word.");
	        	        } catch (DocumentException ed) {
	        	            ed.printStackTrace();
	        	        } catch (FileNotFoundException ed) {
	        	            ed.printStackTrace();
	        	        }
	        	    }
	        	
	        });
	        btnImprimir.setFont(new Font(Font.SERIF, Font.BOLD, 20));
	        btnImprimir.setBounds(931, 572, 136, 21);
	        contentPane.add(btnImprimir);
	        JLabel lblUtilidad = new JLabel("Utilidad Total:");
	        lblUtilidad.setFont(new Font(Font.SERIF, Font.BOLD, 20));
	        lblUtilidad.setBounds(400, 630, 147, 13);
	        contentPane.add(lblUtilidad);
	        
	        textFieldUtilidad = new JTextField();
	        resultado= formato.format(utilidad);
        	
	        textFieldUtilidad.setText(resultado+"");
	        textFieldUtilidad.setEditable(false);
	        textFieldUtilidad.setColumns(10);
	        textFieldUtilidad.setBounds(561, 630, 209, 19);
	        contentPane.add(textFieldUtilidad);
		tabla();
	}
	public RVenta() {
		
		RVenta.prod.clear();
		
		JPanel contentPane = new JPanel();
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 1106, 642);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		JComboBox<String> comboBox = new JComboBox<>();
		
        textFieldTotal.setEditable(false);
        textFieldTotal.setBounds(164, 504, 122, 19);
        contentPane.add(textFieldTotal);
        textFieldTotal.setColumns(10);
        textFieldTotal.setText("");
		 JScrollPane scrollPane = new JScrollPane();
			scrollPane.setBounds(31, 147, 1036, 320);
			contentPane.add(scrollPane);

			
			table_1.setFillsViewportHeight(true);
			table_1.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
			scrollPane.setViewportView(table_1);
        JLabel lblTotal = new JLabel("Total:");
        lblTotal.setFont(new Font(Font.SERIF, Font.BOLD, 20));
        lblTotal.setBounds(31, 504, 58, 14);
        contentPane.add(lblTotal);
        
        JLabel lblRecibido = new JLabel("Recibido:");
        lblRecibido.setFont(new Font(Font.SERIF, Font.BOLD, 20));
        lblRecibido.setBounds(31, 542, 82, 13);
        contentPane.add(lblRecibido);
        
        
        textFieldRecibido.setColumns(10);
        textFieldRecibido.setBounds(164, 541, 122, 19);
        contentPane.add(textFieldRecibido);
        textFieldRecibido.setText("");
        JLabel lblCambio = new JLabel("Cambio:");
        lblCambio.setFont(new Font(Font.SERIF, Font.BOLD, 20));
        lblCambio.setBounds(31, 580, 82, 13);
        contentPane.add(lblCambio);
        
        
        textFieldCambio.setEditable(false);
        textFieldCambio.setColumns(10);
        textFieldCambio.setBounds(164, 579, 122, 19);
        contentPane.add(textFieldCambio);
     //textFieldCambio.setText("");
		//textFieldRecibido.setText("");
		//textFieldTotal.setText("");
        //Añadir opciones al JComboBox
        comboBox.addItem("Efectivo");
        comboBox.addItem("Qr");
        comboBox.addItem("Transferencia");

        // Establecer un valor predeterminado seleccionado
        comboBox.setSelectedItem("Efectivo");
        comboBox.setBounds(561, 503, 209, 21);
        contentPane.add(comboBox);
		JLabel lblRealizarVenta = new JLabel("Realizar Venta");
		lblRealizarVenta.setFont(new Font(Font.SERIF, Font.BOLD, 25));
		lblRealizarVenta.setBounds(31, 42, 285, 30);
		contentPane.add(lblRealizarVenta);
		 JButton btnAgregar = new JButton("Añandir");
	        btnAgregar.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		InventarioVenta inv=new InventarioVenta(false);
	        		inv.setVisible(true);
	        		
    	        	
	        	}
	        });
	        btnAgregar.setFont(new Font(Font.SERIF, Font.BOLD, 20));
	        btnAgregar.setBounds(942, 51, 111, 21);
	        contentPane.add(btnAgregar);
	        
	        JButton btnFinalizar = new JButton("Finalizar");
	        btnFinalizar.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		if(textFieldRecibido.getText().equals("")||textFieldRecibido.getText().equals(null)) {
	        			JOptionPane.showMessageDialog(null, "Debe introducir el monto de dinero recibido");
	        		}else {
	        			 String numeroConPunto = textFieldRecibido.getText().replace(",", ".");
	        				
	        		double  recibido1= Double.parseDouble(numeroConPunto);
	        		numeroConPunto = textFieldTotal.getText().replace(",", ".");
	        		double total1=Double.parseDouble(numeroConPunto);
	        		 if(recibido1!=0) {
	        			if(recibido1>=total1) {
	        				System.out.println("dfadfsaf");
		        			 LocalDate hoy=LocalDate.now();
		        			 LocalTime hora=LocalTime.now();
		        			 Venta v=new Venta(prod, total,recibido,(String) comboBox.getSelectedItem(),hoy,hora,true);
		        			 Main.registrarVenta(v);
		        			 Ventas.tabla_1();
		        			
			        			
		        			 dispose();
		        			 
	        			}
	        		 }
	        	}
	        	}
	        });
	        
	        btnFinalizar.setFont(new Font(Font.SERIF, Font.BOLD, 20));
	        btnFinalizar.setBounds(931, 520, 122, 21);
	        contentPane.add(btnFinalizar);
	        KeyListener keyListener = new KeyAdapter() {
	            public void keyPressed(KeyEvent e) {
	            	if (e.getKeyCode() == KeyEvent.VK_ENTER) {
	                    // Realizar la acción deseada aquí
	                	System.out.println("Rventa dfadfasd");
	            		if(textFieldRecibido.getText().length()==0) {
		        			recibido=0;
		        			System.out.println("rventa "+textFieldRecibido.getText());
		        			System.out.println("Rventa dfadfasd 1");
		        		}else {
		        			String numeroConPunto = textFieldRecibido.getText().replace(",", ".");
		        			recibido=Double.parseDouble(numeroConPunto);
		        			System.out.println("Rventa dfadfasd 2");
		        		}
		        		
	    	        	cambio=recibido-Double.parseDouble(textFieldTotal.getText());
	    	        	resultado= formato.format(cambio);
	    	        	
	    		        textFieldCambio.setText(resultado+"");
	            	}
	            }
	        };
	        textFieldRecibido.addKeyListener(keyListener);
	        JLabel lblMetodoDePago = new JLabel("Metodo de pago:");
	        lblMetodoDePago.setFont(new Font(Font.SERIF, Font.BOLD, 20));
	        lblMetodoDePago.setBounds(391, 496, 177, 30);
	        contentPane.add(lblMetodoDePago);
	        
	        JButton btnImprimir = new JButton("Imprimir");
	        btnImprimir.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		 Document document = new Document();
	        		 String[] columnNames = {"Producto", "Cantidad", "Precio Venta","Precio Vendido","Utilidad"};
	        		 double ut=0;
	        			if(textFieldRecibido.getText().length()==0) {
		        			recibido=0;
		        			System.out.println("rventa "+textFieldRecibido.getText());
		        			System.out.println("Rventa dfadfasd 1");
		        		}else {
		        			String numeroConPunto = textFieldRecibido.getText().replace(",", ".");
		        			recibido=Double.parseDouble(numeroConPunto);
		        			System.out.println("Rventa dfadfasd 2");
		        		}
		        		
	    	        	cambio=recibido-Double.parseDouble(textFieldTotal.getText());
	    	        	resultado= formato.format(cambio);
	    	        	
	    		        textFieldCambio.setText(resultado+"");
	        	        try {
	        	            // Crear el archivo de salida
	        	        	FileOutputStream fos = null;
		        	           
	    					int ic=0;
	    					 String nombreArchivo = "Venta"+ic+".pdf";

	    				        // Verificar si el archivo ya existe
	    						File archivo = new File(nombreArchivo);;
	    				        while (archivo.exists()) {
	    				        	nombreArchivo = "Venta"+ic+".pdf";
	    				        archivo= new File(nombreArchivo);
	    				        ic++;
	    				        }
	         	           
	    													
	         	           fos = new FileOutputStream(nombreArchivo);
	        	            PdfWriter.getInstance(document, fos);

	        	            // Abrir el documento
	        	            document.open();

	        	            // Crear la tabla y establecer las columnas
	        	          
	        	            com.itextpdf.text.pdf.PdfPTable table = new com.itextpdf.text.pdf.PdfPTable(5);

	        	            
	        	            // Agregar los encabezados de columna a la tabla
	        	            for (int i = 0; i < 5; i++) {
	        	            	table.addCell(columnNames[i]);
	        	            }
	        	            ut=0;
	        	            // Agregar los datos de la tabla a la tabla PDF
	        	            for (int row = 0; row < prod.size(); row++) {
	        	                
	        	                    table.addCell(prod.get(row).getNombre());
	        	                    table.addCell(prod.get(row).getCantidad()+"");
	        	                    table.addCell(prod.get(row).getPrecioCompra()+"");
	        	                    table.addCell(prod.get(row).getPrecioVendido()+"");
	        	                    table.addCell(prod.get(row).getUtilidad()+"");
	        	                    ut=ut+prod.get(row).getUtilidad()*prod.get(row).getCantidad();
	        	                
	        	            }
	        	            document.add(new Paragraph("Datos de Venta: \nFecha: "+LocalDate.now()+"\nHora: "+LocalTime.now()+"\n"));
	        	            // Agregar la tabla al documento
	        	            document.add(table);
	        	            document.add(new Paragraph("Total: "+total+"\nRecibido: "+recibido+"\nCambio: "+cambio+"\nTotal utilidad: "+ut));
	        	            
	        	            
	        	            // Cerrar el documento
	        	            document.close();

	        	          //  System.out.println("La tabla se ha exportado correctamente como documento Word.");
	        	        } catch (DocumentException ed) {
	        	            ed.printStackTrace();
	        	        } catch (FileNotFoundException ed) {
	        	            ed.printStackTrace();
	        	        }
	        	    }
	        	
	        });
	        btnImprimir.setFont(new Font(Font.SERIF, Font.BOLD, 20));
	        btnImprimir.setBounds(931, 572, 136, 21);
	        contentPane.add(btnImprimir);
	        
	        JLabel lblUtilidad = new JLabel("Utilidad Total:");
	        lblUtilidad.setFont(new Font(Font.SERIF, Font.BOLD, 20));
	        lblUtilidad.setBounds(391, 542, 147, 13);
	        contentPane.add(lblUtilidad);
	        
	        textFieldUtilidad = new JTextField();
	        resultado= formato.format(utilidad);
        	
	        textFieldCambio.setText(resultado+"");
	        textFieldUtilidad.setText(resultado+"");
	        textFieldUtilidad.setEditable(false);
	        textFieldUtilidad.setColumns(10);
	        textFieldUtilidad.setBounds(561, 541, 209, 19);
	        contentPane.add(textFieldUtilidad);
		tabla();
	}
	
	
	    // Método para crear el menú flotante con los datos de la fila seleccionada
	    private static JPopupMenu createPopupMenu(String nombre, int cantidad, double precioVendido) {
	        JPopupMenu popupMenu = new JPopupMenu();

	        // Crear botones con las acciones deseadas
	        JButton boton1 = new JButton("Eliminar");
	        boton1.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                // Acción del botón 1
	               ProductoVendido ord=null;
	            	for(ProductoVendido i:prod) {
	            	   if(i.getNombre().equals(nombre)) {
	            		  ord=i;
	            	   }
	               }
	                
	               prod.remove(ord);
	               tabla();
	            }
	        });

	        JButton boton2 = new JButton("Actualizar");
	        boton2.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	            
	 				SeleccionarProducto sd=new SeleccionarProducto(nombre, cantidad, precioVendido,false);
	 				sd.setVisible(true);
	 				
	            }
	        });

	       

	        

	        // Agregar los botones al menú flotante
	        popupMenu.add(boton1);
	        popupMenu.add(boton2);
	     
	        //popupMenu.add(boton4);

	        return popupMenu;
	    }
	    public static void tabla() {
	    	
int cdd=prod.size();
	    	System.out.println("cdd: "+cdd);
	        String[][] data = new String[cdd][5];
	        int c = 0;
	         total=0;
	         utilidad=0;
	        for (ProductoVendido i :prod) {
	        	
	        	//System.out.println(prod.get(0).getNombre());
	        		data[c][0] = i.getNombre();
	                data[c][1] = i.getCantidad() + "";
	                data[c][2] = i.getPrecioVendido()+"";
	                data[c][3] = i.getUtilidad()+"";
	                c++;    
	        	total=total+i.getCantidad()*i.getPrecioVendido();
	        	utilidad=utilidad+i.getUtilidad()*i.getCantidad();
	        }
	        resultado= formato.format(total);
        	
	       
	        textFieldTotal.setText(resultado+"");
	        resultado= formato.format(utilidad);
	        textFieldUtilidad.setText(resultado+"");
	        resultado= formato.format(total);
	        textFieldRecibido.setText(resultado+"");
	        if(textFieldRecibido.getText().length()==0) {
    			recibido=0;
    			System.out.println("rventa "+textFieldRecibido.getText());
    			System.out.println("Rventa dfadfasd 1");
    		}else {
    			//System.out.println("textofieldrecibiod: "+textFieldRecibido.getText());
    			String numeroConPunto = textFieldRecibido.getText().replace(",", ".");
    			recibido=Double.parseDouble(numeroConPunto);
    			System.out.println("Rventa dfadfasd 2");
    		}
	        String numeroConPunto = textFieldTotal.getText().replace(",", ".");
			recibido=Double.parseDouble(numeroConPunto);
			
        	cambio=recibido-Double.parseDouble(numeroConPunto);
        	 resultado= formato.format(cambio);
        	textFieldCambio.setText(resultado+"");
	        // Nombres de columna
	        String[] columnNames = {"Producto", "Cantidad", "Precio Vendido","Utilidad"};
	        // Crear la tabla con los datos y nombres de columna
	       
	        DefaultTableModel model = new DefaultTableModel(data, columnNames);
	       
			// Asignar el modelo a la instancia existente de JTable
			table_1.setModel(model);
			 TableColumn column = table_1.getColumnModel().getColumn(0);
		        column.setPreferredWidth(500);
			 table_1.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
		        	
		            public void valueChanged(ListSelectionEvent e) {
		            	
		       
		                if (!e.getValueIsAdjusting()) {
		                    int selectedRow = table_1.getSelectedRow();
		                    if (selectedRow != -1) {
		                        // Obtener los datos de la fila seleccionada
		                        String nombre = (String) table_1.getValueAt(selectedRow, 0);
		                        int cantidad = Integer.parseInt((String) table_1.getValueAt(selectedRow, 1));
		                        double preciovendido = Double.parseDouble((String) table_1.getValueAt(selectedRow, 2));
		                       

		                        // Mostrar el menú flotante en la posición de la fila seleccionada
		                        JPopupMenu popupMenu = createPopupMenu(nombre, cantidad,preciovendido);
		                        popupMenu.show(table_1, 0, table_1.getRowHeight() * selectedRow);
		                    }
		                }
		            }

					
		        });
		}
}
