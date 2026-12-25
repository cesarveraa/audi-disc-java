package poo;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.JTable;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.awt.Panel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.lang.reflect.Array;
import java.sql.SQLException;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.BoxLayout;

public class Inventario extends JFrame {

    
	 private static  JTable table_1 = new JTable();
    private ArrayList<Producto> res;
    private static  Panel panelSuperior=null;
    
    private static JTextField textFieldBuscar2;
    private static JTextField textFieldBuscar;
    public Inventario() {
    	res=new ArrayList<>();
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 1106, 626);

        JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new GridLayout(1, 0, 0, 0));
       
        Panel panelSuperior_1 = new Panel();
        contentPane.add(panelSuperior_1);
        panelSuperior_1.setLayout(null);
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font(Font.SERIF, Font.PLAIN, 19));
        lblNombre.setBounds(292, 28, 127, 30);
        panelSuperior_1.add(lblNombre);
        
        JLabel lblMarca = new JLabel("Marca:");
        lblMarca.setFont(new Font(Font.SERIF, Font.PLAIN, 19));
        lblMarca.setBounds(292, 84, 127, 30);
        panelSuperior_1.add(lblMarca);
        JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(31, 147, 1036, 320);
		panelSuperior_1.add(scrollPane);
		
		table_1.setFillsViewportHeight(true);
		table_1.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		scrollPane.setViewportView(table_1);
        textFieldBuscar2 = new JTextField();
        textFieldBuscar2.setFont(new Font(Font.SERIF, Font.PLAIN, 17));
        textFieldBuscar2.setColumns(10);
        textFieldBuscar2.setBounds(429, 86, 265, 30);
        panelSuperior_1.add(textFieldBuscar2);
        
        textFieldBuscar = new JTextField();
        textFieldBuscar.setFont(new Font(Font.SERIF, Font.PLAIN, 17));
        textFieldBuscar.setColumns(10);
        textFieldBuscar.setBounds(429, 31, 265, 30);
        panelSuperior_1.add(textFieldBuscar);
        
        JLabel lblInventario = new JLabel("Inventario");
        lblInventario.setFont(new Font(Font.SERIF, Font.BOLD, 25));
        lblInventario.setBounds(24, 30, 200, 30);
        panelSuperior_1.add(lblInventario);
        KeyListener keyListener = new KeyAdapter() {
        	public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    // Realizar la acción deseada aquí
                	if(textFieldBuscar.getText().length()>0 &&textFieldBuscar2.getText().length()>0) {
                		res=Main.buscar(textFieldBuscar.getText(),textFieldBuscar2.getText());
                	
                    	tablaResultado(res);
                	}else {
                		if(textFieldBuscar.getText().length()>0 ) {
                			res=Main.buscar(textFieldBuscar.getText());
                        	
                        	tablaResultado(res);
                		}else {
                			res=Main.buscar(textFieldBuscar2.getText());
                        	
                        	tablaResultado(res);
                		}
                		
                	}
                	
                }
            }
        };
        textFieldBuscar.addKeyListener(keyListener);
        textFieldBuscar2.addKeyListener(keyListener);
      
        JButton btnBuscar = new JButton("Buscar\r\n");
        btnBuscar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		
        		//Main.buscar(textFieldBuscar.getText());
        		if(textFieldBuscar.getText().length()>0 &&textFieldBuscar2.getText().length()>0) {
            		res=Main.buscar(textFieldBuscar.getText(),textFieldBuscar2.getText());
            	
                	tablaResultado(res);
            	}else {
            		if(textFieldBuscar.getText().length()>0 ) {
            			res=Main.buscar(textFieldBuscar.getText());
                    	
                    	tablaResultado(res);
            		}else {
            			res=Main.buscar(textFieldBuscar2.getText());
                    	
                    	tablaResultado(res);
            		}
            		
            	}
        	}
        });
        btnBuscar.setFont(new Font(Font.SERIF, Font.BOLD, 17));
        btnBuscar.setBounds(704, 88, 96, 28);
        panelSuperior_1.add(btnBuscar);
        
        
                JButton btnVolver = new JButton("Volver");
                btnVolver.setBounds(20, 520, 102, 31);
                panelSuperior_1.add(btnVolver);
                btnVolver.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        dispose();
                    }
                });
                btnVolver.setFont(new Font(Font.SERIF, Font.BOLD, 19));
                
                        JButton btnAniadir = new JButton("Añadir");
                        btnAniadir.setBounds(156, 520, 120, 31);
                        panelSuperior_1.add(btnAniadir);
                        btnAniadir.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                Agregar ag = new Agregar();
                                ag.setVisible(true);
                            }
                        });
                        btnAniadir.setFont(new Font(Font.SERIF, Font.BOLD, 19));
                        JButton btnActualizar = new JButton("Actualizar");
                        btnActualizar.addActionListener(new ActionListener() {
                        	public void actionPerformed(ActionEvent e) {
                        		Inventario inv =new Inventario();
                        		inv.setVisible(true);
                        		dispose();
                        	}
                        });
                        btnActualizar.setFont(new Font(Font.SERIF, Font.BOLD, 19));
                        btnActualizar.setBounds(660, 527, 139, 31);
                        panelSuperior_1.add(btnActualizar);
                        tabla();
                        
    }
    public static void tablaResultado(ArrayList<Producto> res) {
    	int cdd=0;
    	for(Producto i:res) {
    		if(i.isEstado()) {
    			cdd++;
    		}
    	}
        String[][] data = new String[cdd][4];
        int c = 0;
        for (Producto i : res) {
        	if(i.isEstado()) {
        		System.out.println(i.isEstado());
        		data[c][0] = i.getNombre();
                data[c][1] = i.getCantidad() + "";
                data[c][2] = i.getPrecioCompra() + "";
                data[c][3] = i.getPrecioVenta() + "";
                c++;    
        	}
        	
        }

        // Nombres de columna
        String[] columnNames = {"Producto", "Cantidad", "Precio Compra", "Precio Venta"};
        DefaultTableModel model = new DefaultTableModel(data, columnNames);
	       
		// Asignar el modelo a la instancia existente de JTable
		table_1.setModel(model);
		 TableColumn column = table_1.getColumnModel().getColumn(0);
	        column.setPreferredWidth(500);
        // Crear un JScrollPane y agregar la tabla a él
        


        // Agregar un listener de selección de fila a la tabla
        table_1.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int selectedRow = table_1.getSelectedRow();
                    if (selectedRow != -1) {
                        // Obtener los datos de la fila seleccionada
                        String nombre = (String) table_1.getValueAt(selectedRow, 0);
                        int cantidad = Integer.parseInt((String) table_1.getValueAt(selectedRow, 1));
                        double precioCompra = Double.parseDouble((String) table_1.getValueAt(selectedRow, 2));
                        double precioVenta = Double.parseDouble((String) table_1.getValueAt(selectedRow, 3));

                        // Mostrar el menú flotante en la posición de la fila seleccionada
                        JPopupMenu popupMenu = createPopupMenu(nombre, cantidad, precioCompra, precioVenta);
                        popupMenu.show(table_1, 0, table_1.getRowHeight() * selectedRow);
                    }
                }
            }

			
        });
    }
    public static void tabla() {
    	int cdd=0;
    	for(Producto i:Main.inv) {
    		if(i.isEstado()) {
    			cdd++;
    		}
    	}
        String[][] data = new String[cdd][4];
        int c = 0;
        for (Producto i : Main.inv) {
        	if(i.isEstado()) {
        		System.out.println(i.isEstado());
        		data[c][0] = i.getNombre();
                data[c][1] = i.getCantidad() + "";
                data[c][2] = i.getPrecioCompra() + "";
                data[c][3] = i.getPrecioVenta() + "";
                c++;    
        	}
        	
        }

        // Nombres de columna
        String[] columnNames = {"Producto", "Cantidad", "Precio Compra", "Precio Venta"};
        DefaultTableModel model = new DefaultTableModel(data, columnNames);
	       
		// Asignar el modelo a la instancia existente de JTable
		table_1.setModel(model);
        TableColumn column = table_1.getColumnModel().getColumn(0);
        column.setPreferredWidth(500);
        // Crear un JScrollPane y agregar la tabla a él

        // Agregar un listener de selección de fila a la tabla
        table_1.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int selectedRow = table_1.getSelectedRow();
                    if (selectedRow != -1) {
                        // Obtener los datos de la fila seleccionada
                        String nombre = (String) table_1.getValueAt(selectedRow, 0);
                        int cantidad = Integer.parseInt((String) table_1.getValueAt(selectedRow, 1));
                        double precioCompra = Double.parseDouble((String) table_1.getValueAt(selectedRow, 2));
                        double precioVenta = Double.parseDouble((String) table_1.getValueAt(selectedRow, 3));

                        // Mostrar el menú flotante en la posición de la fila seleccionada
                        JPopupMenu popupMenu = createPopupMenu(nombre, cantidad, precioCompra, precioVenta);
                        popupMenu.show(table_1, 0, table_1.getRowHeight() * selectedRow);
                    }
                }
            }

			
        });
    }
    
    // Método para crear el menú flotante con los datos de la fila seleccionada
    private static JPopupMenu createPopupMenu(String nombre, int cantidad, double precioCompra, double precioVenta) {
        JPopupMenu popupMenu = new JPopupMenu();

        // Crear botones con las acciones deseadas
        JButton boton1 = new JButton("Eliminar");
        boton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Acción del botón 1
                Producto pr=new Producto(nombre,cantidad,precioCompra,precioVenta, true);
                try {
					Main.eliminar(pr);
					Inventario.tabla();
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
            	 Producto pr=new Producto(nombre,cantidad,precioCompra,precioVenta, true);
             
                	Actualizar act=new Actualizar(pr);
                	act.setVisible(true);
 					//Main.actualizar(pr,prnuevo);
 					Inventario.tabla();
 				
            }
        });


        

        // Agregar los botones al menú flotante
        popupMenu.add(boton1);
        popupMenu.add(boton2);

       
        return popupMenu;
    }
}
