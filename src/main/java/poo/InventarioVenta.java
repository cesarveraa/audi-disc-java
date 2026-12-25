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
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.lang.reflect.Array;
import java.sql.SQLException;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.BoxLayout;

public class InventarioVenta extends JFrame {

    
    private JTextField textFieldBuscar;
    private static  JTable table_1 = new JTable();
    private ArrayList<Producto> res;
    public static boolean d=true;
    private static JButton btnVolver;
    private static boolean cer;
    private static JTextField textFieldBuscar2;
    private static JLabel lblNombre;
    private static JLabel lblMarca;
    public InventarioVenta(boolean cer) {
    	this.cer=cer;
    	res=new ArrayList<>();
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 1117, 626);

        JPanel contentPane= new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new GridLayout(1, 0, 0, 0));
        
      
        Panel panelSuperior_1 = new Panel();
        contentPane.add(panelSuperior_1);
        panelSuperior_1.setLayout(null);

        JLabel lblInventario = new JLabel("Inventario");
        lblInventario.setFont(new Font(Font.SERIF, Font.BOLD, 25));
        lblInventario.setBounds(24, 30, 127, 30);
        panelSuperior_1.add(lblInventario);
        JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(31, 147, 1036, 320);
		panelSuperior_1.add(scrollPane);
		
		table_1.setFillsViewportHeight(true);
		table_1.setFont(new Font(Font.SERIF, Font.PLAIN, 18));
		scrollPane.setViewportView(table_1);
        textFieldBuscar = new JTextField();
        textFieldBuscar.setFont(new Font(Font.SERIF, Font.PLAIN, 17));
        textFieldBuscar.setBounds(407, 33, 265, 30);
        panelSuperior_1.add(textFieldBuscar);
        textFieldBuscar2 = new JTextField();
        textFieldBuscar2.setFont(new Font(Font.SERIF, Font.PLAIN, 17));
        textFieldBuscar2.setColumns(10);
        textFieldBuscar2.setBounds(407, 88, 265, 30);
        panelSuperior_1.add(textFieldBuscar2);
        
        lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font(Font.SERIF, Font.PLAIN, 19));
        lblNombre.setBounds(270, 30, 127, 30);
        panelSuperior_1.add(lblNombre);
        
        lblMarca = new JLabel("Marca:");
        lblMarca.setFont(new Font(Font.SERIF, Font.PLAIN, 19));
        lblMarca.setBounds(270, 86, 127, 30);
        panelSuperior_1.add(lblMarca);
        textFieldBuscar.setColumns(10);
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
        btnBuscar.setBounds(703, 65, 96, 28);
        panelSuperior_1.add(btnBuscar);
        
        
                btnVolver = new JButton("Volver");
                btnVolver.setBounds(20, 520, 102, 31);
                panelSuperior_1.add(btnVolver);
                btnVolver.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        dispose();
                    }
                });
                btnVolver.setFont(new Font(Font.SERIF, Font.BOLD, 19));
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
        // Crear la tabla con los datos y nombres de columna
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
                        Producto p=new Producto(nombre,cantidad,precioCompra,precioVenta,true);
                        if(cer) {
                        	System.out.println("sfddafd2342");
                        	if(d) {
                        		 SeleccionarProducto ve=new SeleccionarProducto(p,true);
                                 ve.setVisible(true);
                                 d=false;
                        	}
                        	
                        }else {
                        	System.out.println("sfddafd23425454");
                        	if(d) {
                       		 SeleccionarProducto ve=new SeleccionarProducto(p,false);
                                ve.setVisible(true);
                                d=false;
                       	}
                        }
                       
                        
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
        // Crear la tabla con los datos y nombres de columna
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
                    	boolean band=true;
                    	
                        // Obtener los datos de la fila seleccionada
                        String nombre = (String) table_1.getValueAt(selectedRow, 0);
                        int cantidad = Integer.parseInt((String) table_1.getValueAt(selectedRow, 1));
                        double precioCompra = Double.parseDouble((String) table_1.getValueAt(selectedRow, 2));
                        double precioVenta = Double.parseDouble((String) table_1.getValueAt(selectedRow, 3));
                        Producto p=new Producto(nombre,cantidad,precioCompra,precioVenta,true);
                      for(ProductoVendido f:RVenta.prod) {
                    	  if(f.getNombre().equals(p.getNombre())) {
                    		  band=false;
                    	  }
                      }
                     
                    	  if(cer) {
                          	System.out.println("sfddafd2342");
                          	if(d) {
                          		SeleccionarProducto ve=new SeleccionarProducto(p,true);
                                ve.setVisible(true);
                                d=false;
                          	}
                          	 
                               
                          }else {
                        	  if(!band) {
                        		  if(d) {
                        			  d=false;
                           	   JOptionPane.showMessageDialog(null, "El articulo elegido, ya esta seleccionado");
                           	  
                           	 d=true;
                        		  }
                        		  
                              }else {
                            	  System.out.println("sfddafd23425454");
                            	  if(d) {
                                		SeleccionarProducto ve=new SeleccionarProducto(p,false);
                                      ve.setVisible(true);
                                      d=false;
                                	}
                              }
                          	
                          }
                      
                        
                    }
                }
            }

			
        });
    }
}