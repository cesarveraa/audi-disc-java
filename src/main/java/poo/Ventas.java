package poo;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class Ventas extends JFrame {

	private static JPanel contentPane;
	private JTextField textFieldBuscarVentas;
	private JButton btnActualizar;
	private JButton btnVenta;
	private JMenuItem mntmVistaProducto;
	private static JTable table_1 = new JTable();
	static ArrayList<ProductoVendido> prod;
	static ArrayList<Venta> resultados;
	private static boolean f;
	private static JTextField textField;
	/**
	 * Create the frame.
	 */
	public Ventas() {
		f=false;
		resultados=new  ArrayList<>();
		prod=new ArrayList<>();
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 1163, 806);
		 setExtendedState(JFrame.MAXIMIZED_BOTH);
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mnVista = new JMenu("Vista");
		menuBar.add(mnVista);

		mntmVistaProducto = new JMenuItem("Productos singulares");
		mntmVistaProducto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				f=true;
				tabla();
			}
		});
		mnVista.add(mntmVistaProducto);

		JMenuItem mntmVentas = new JMenuItem("Ventas");
		mntmVentas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				f=false;
				tabla_1();
			}
		});
		mnVista.add(mntmVentas);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblControlDeVentas = new JLabel("Control de ventas");
		lblControlDeVentas.setFont(new Font(Font.SERIF, Font.BOLD, 27));
		lblControlDeVentas.setBounds(31, 41, 290, 42);
		contentPane.add(lblControlDeVentas);

		textFieldBuscarVentas = new JTextField();
		textFieldBuscarVentas.setFont(new Font(Font.SERIF, Font.PLAIN, 17));
		textFieldBuscarVentas.setBounds(31, 93, 959, 26);
		 KeyListener keyListener = new KeyAdapter() {
	            public void keyPressed(KeyEvent e) {
	                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
	                	if(textFieldBuscarVentas.getText().length()>0) {
	    					resultados= Main.buscarV(textFieldBuscarVentas.getText());
	    					tablaResultado(resultados);
	    				}
	                }
	            }
	        };
	        
	        textFieldBuscarVentas.addKeyListener(keyListener);
		contentPane.add(textFieldBuscarVentas);
		textFieldBuscarVentas.setColumns(10);

		JButton btnBuscarVentas = new JButton("Buscar");
		btnBuscarVentas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(textFieldBuscarVentas.getText().length()>0) {
					resultados= Main.buscarV(textFieldBuscarVentas.getText());
					tablaResultado(resultados);
				}
				
			}
		});
		btnBuscarVentas.setFont(new Font(Font.SERIF, Font.BOLD, 17));
		btnBuscarVentas.setBounds(1012, 95, 112, 24);
		contentPane.add(btnBuscarVentas);

		btnActualizar = new JButton("Actualizar");
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Ventas ventas=new Ventas();
				ventas.setVisible(true);
				try {
					Main.reiniciar();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				dispose();
			}
		});
		btnActualizar.setFont(new Font(Font.SERIF, Font.BOLD, 17));
		btnActualizar.setBounds(33, 580, 151, 24);
		contentPane.add(btnActualizar);

		btnVenta = new JButton("Venta");
		btnVenta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(!f) {
					RVenta rv=new RVenta();
					rv.setVisible(true);
				}else {
					InventarioVenta inv=new InventarioVenta(true);
	        		inv.setVisible(true);
					
				}
			
			}
		});
		btnVenta.setFont(new Font(Font.SERIF, Font.BOLD, 17));
		btnVenta.setBounds(1035, 580, 112, 24);
		contentPane.add(btnVenta);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(31, 147, 1093, 408);
		contentPane.add(scrollPane);

		
		table_1.setFillsViewportHeight(true);
		table_1.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		scrollPane.setViewportView(table_1);
		
		JLabel lblNewLabel = new JLabel("Total Vendido:");
		lblNewLabel.setFont(new Font(Font.SERIF, Font.BOLD, 18));
		lblNewLabel.setBounds(36, 631, 149, 13);
		contentPane.add(lblNewLabel);
		
		textField = new JTextField();
		textField.setEditable(false);
		textField.setBounds(195, 630, 174, 19);
		contentPane.add(textField);
		textField.setColumns(10);
		
		
		tabla_1();
	}
	public static void tablaResultado(ArrayList<Venta> res) {
		int cdd = 0;
		for (Venta i : res) {
			if (i.isEstado()) {
				for (ProductoVendido j : i.getProd()) {
					cdd++;
				}
				
			}
		}
		String[][] data = new String[cdd][4];
		int c = 0;
		for (Venta i :res) {
			if (i.isEstado()) {
				for (ProductoVendido j : i.getProd()) {
					data[c][0] = j.getNombre();
					data[c][1] = j.getCantidad() + "";
					data[c][2] = j.getPrecioVendido() + "";
					data[c][3] = i.getHora() + "";
					c++;
				}
			}
		}

		// Nombres de columna
		String[] columnNames = { "Producto", "Cantidad", "Precio Vendido", "Hora" };
		// Crear el modelo de la tabla con los datos y nombres de columna
		DefaultTableModel model = new DefaultTableModel(data, columnNames);
		
		// Asignar el modelo a la instancia existente de JTable
		table_1.setModel(model);
		TableColumn column = table_1.getColumnModel().getColumn(0);
        column.setPreferredWidth(400);
    }
	public static void tablaResultado_1(ArrayList<Venta> res) {
		int cdd = 0;
		for (Venta i : res) {
			if (i.isEstado()) {
				cdd++;
			}
		}
		String[][] data = new String[cdd][5];
		int c = 0;
		for (Venta i : res) {
			if (i.isEstado()) {
				data[c][0] = i.getProd().get(0).getNombre() + "...";
				data[c][1] = i.getTotalPagado() + "";
				data[c][2] = i.getTotalCancelado() + "";
				data[c][3] = (i.getTotalCancelado()-i.getTotalPagado()) + "";
				data[c][4] = i.getHora() + "";
				c++;
			}
		}

		// Nombres de columna
		String[] columnNames = { "Productos", "Total", "Recibido", "Cambio", "Hora" };
		// Crear el modelo de la tabla con los datos y nombres de columna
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
						String nombre = (String) table_1.getValueAt(selectedRow, 0);
						double total = Integer.parseInt((String) table_1.getValueAt(selectedRow, 1));
						double recibido = Double.parseDouble((String) table_1.getValueAt(selectedRow, 2));
						String ho=(String) table_1.getValueAt(selectedRow, 3);
						LocalTime hora = LocalTime.of(Integer.parseInt(ho.substring(0,3)), Integer.parseInt(ho.substring(4,6)),Integer.parseInt(ho.substring(7)));

						// Mostrar el menú flotante en la posición de la fila seleccionada
						JPopupMenu popupMenu = createPopupMenu(nombre, total, recibido, hora);
						popupMenu.show(table_1, 0, table_1.getRowHeight() * selectedRow);
					}
				}
			}
			});

    }
	public static void tabla() {
		int cdd = 0;
		for (Venta i : Main.ventasHoy) {
			if (i.isEstado()) {
				for (ProductoVendido j : i.getProd()) {
					cdd++;
				}
				
			}
		}
		String[][] data = new String[cdd][4];
		int c = 0;
		for (Venta i : Main.ventasHoy) {
			if (i.isEstado()) {
				for (ProductoVendido j : i.getProd()) {
					data[c][0] = j.getNombre();
					data[c][1] = j.getCantidad() + "";
					data[c][2] = j.getPrecioVendido() + "";
					data[c][3] = i.getHora() + "";
					c++;
				}
			}
		}

		// Nombres de columna
		String[] columnNames = { "Producto", "Cantidad", "Precio Vendido", "Hora" };
		// Crear el modelo de la tabla con los datos y nombres de columna
		DefaultTableModel model = new DefaultTableModel(data, columnNames);

		// Asignar el modelo a la instancia existente de JTable
		table_1.setModel(model);
		TableColumn column = table_1.getColumnModel().getColumn(0);
        column.setPreferredWidth(400);
        double total=0;
		for(Venta i:Main.ventasHoy) {
			if(i.isEstado()) {
				total=total+i.getTotalPagado();
				
			}
			System.out.println("total"+total);
		}
		textField.setText(""+total);
	}

	public static void tabla_1() {
		int cdd = 0;
		for (Venta i : Main.ventasHoy) {
			if (i.isEstado()) {
				cdd++;
				System.out.println("Ventas: "+cdd);
				System.out.println("prod: "+i.getProd().size() );
			}
		}
		String[][] data = new String[cdd][5];
		int c = 0;
		for (Venta i : Main.ventasHoy) {
			if (i.isEstado()) {
				data[c][0] = i.getProd().get(0).getNombre() + "...";
				data[c][1] = i.getTotalPagado() + "";
				data[c][2] = i.getTotalCancelado() + "";
				data[c][3] = (i.getTotalCancelado()-i.getTotalPagado()) + "";
				data[c][4] = i.getHora() + "";
				c++;
			}
		}

		// Nombres de columna
		String[] columnNames = { "Productos", "Total", "Recibido", "Cambio", "Hora" };
		// Crear el modelo de la tabla con los datos y nombres de columna
		DefaultTableModel model = new DefaultTableModel(data, columnNames);
		double total=0;
		for(Venta i:Main.ventasHoy) {
			if(i.isEstado()) {
				total=total+i.getTotalPagado();
				
			}
			System.out.println("total"+total);
		}
		textField.setText(""+total);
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
						double total = Double.parseDouble((String) table_1.getValueAt(selectedRow, 1));
						double recibido = Double.parseDouble((String) table_1.getValueAt(selectedRow, 2));
						String ho=(String) table_1.getValueAt(selectedRow, 4);
						System.out.println(ho);
						LocalTime hora=null;
						if(ho.length()>5) {
							if(ho.length()<10) {
								hora = LocalTime.of(Integer.parseInt(ho.substring(0,2)), Integer.parseInt(ho.substring(3,5)),Integer.parseInt(ho.substring(6)));
							}else {
								hora = LocalTime.of(Integer.parseInt(ho.substring(0,2)), Integer.parseInt(ho.substring(3,5)),Integer.parseInt(ho.substring(6,8)));
							}
						}else {
							hora = LocalTime.of(Integer.parseInt(ho.substring(0,2)), Integer.parseInt(ho.substring(3,5)));

						}
						
						// Mostrar el menú flotante en la posición de la fila seleccionada
						JPopupMenu popupMenu = createPopupMenu(nombre, total, recibido, hora);
						popupMenu.show(table_1, 0, table_1.getRowHeight() * selectedRow);
					}
				}
			}
			}); 

	}

	


	private static JPopupMenu createPopupMenu(String nombre, double total, double recibido, LocalTime hora) {
        JPopupMenu popupMenu = new JPopupMenu();
        
        // Crear botones con las acciones deseadas
        JButton boton1 = new JButton("Eliminar");
        boton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Acción del botón 1
            	Venta v=null;
            	for(Venta i: Main.ventasHoy) {
            		if(i.getHora().equals(hora)) {
            			v=i;
            		}
            	}
                try {
					Main.eliminarVenta(v);
					Ventas.tabla_1();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
              
               
            }
        });

        JButton boton2 = new JButton("Actualizar");
        boton2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            //	 Producto pr=new Producto(nombre,cantidad,precioCompra,precioVenta, true);
            	Venta v=null;
            	for(Venta i: Main.ventasHoy) {
            		if(i.getHora().equals(hora)) {
            			v=i;
            		}
            	}
            	for(ProductoVendido  j: v.getProd()) {
   				 System.out.println("VEndta anterior: ");
   				 System.out.println("Ca: "+j.getCantidad());
   			 }
   			//Main.ventaAux=v;
            	RVenta rv=new RVenta(v);
            	rv.setVisible(true);
                	//Actualizar act=new Actualizar(pr);
                //act.setVisible(true);
 					//Main.actualizar(pr,prnuevo);
 					//Inventario.tabla();
 				
            }
        });

        

        

        // Agregar los botones al menú flotante
        popupMenu.add(boton1);
        popupMenu.add(boton2);
       
        //popupMenu.add(boton4);

        return popupMenu;
    }
}
