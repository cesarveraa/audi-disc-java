package poo;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;

public class Registros extends JFrame {

	private JPanel contentPane;
	private JTextField textFieldInicial;
	private JTextField textFieldfinal;
	private static LocalDate di = null,df=null;
	private static ArrayList<String> 	d1=new ArrayList<>();;
	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the frame.
	 */
	public Registros() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 1041, 710);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblRegistro = new JLabel("Registro de ventas");
		lblRegistro.setFont(new Font(Font.SERIF, Font.BOLD, 40));
		lblRegistro.setBounds(10, 22, 467, 59);
		contentPane.add(lblRegistro);
		
		JLabel lblFechaInicial = new JLabel("Fecha Inicial (dd/mm/aa)");
		lblFechaInicial.setFont(new Font(Font.SERIF, Font.BOLD, 21));
		lblFechaInicial.setBounds(20, 96, 234, 25);
		contentPane.add(lblFechaInicial);
		
		textFieldInicial = new JTextField();
		textFieldInicial.setBounds(286, 102, 159, 19);
		contentPane.add(textFieldInicial);
		textFieldInicial.setColumns(10);
		
		JLabel lblFechaIFinal = new JLabel("Fecha Final (dd/mm/aa)");
		lblFechaIFinal.setFont(new Font(Font.SERIF, Font.BOLD, 21));
		lblFechaIFinal.setBounds(20, 135, 234, 25);
		contentPane.add(lblFechaIFinal);
		
		textFieldfinal = new JTextField();
		textFieldfinal.setColumns(10);
		textFieldfinal.setBounds(286, 141, 159, 19);
		contentPane.add(textFieldfinal);
		JTextArea textArea = new JTextArea();
		textArea.setBounds(20, 182, 980, 552);
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setBounds(20, 182, 980, 424);
		contentPane.add(scrollPane);

		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				String du=null;
				if(textFieldfinal.getText().length()>0 && textFieldInicial.getText().length()>0) {
					try {
					    String[] datos = textFieldfinal.getText().split("/");
					    int d = Integer.parseInt(datos[0]);
					    int m = Integer.parseInt(datos[1]);
					    int a = Integer.parseInt(datos[2]);

					    if (a > 100) {
					        df = LocalDate.of(a, m, d);
					    } else {
					        a = a + 2000;
					        df = LocalDate.of(a, m, d);
					    }

					    datos = textFieldInicial.getText().split("/");
					    d = Integer.parseInt(datos[0]);
					    m = Integer.parseInt(datos[1]);
					    a = Integer.parseInt(datos[2]);

					    if (a > 100) {
					        di = LocalDate.of(a, m, d);
					    } else {
					        a = a + 2000;
					        di = LocalDate.of(a, m, d);
					    }

					} catch (NumberFormatException ez) {
					    // Aquí manejas la excepción
					    JOptionPane.showMessageDialog(null, "Error en colocar la fecha, debe usar el formato: (dd/mm/aa)");

					    // Opcionalmente, puedes mostrar un mensaje de error en una ventana de diálogo o hacer otra acción apropiada.
					}
				
							try {
								d1=Main.registroDias(di,df);
							} catch (SQLException e1) {
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}
					textArea.setText("Registro de los dias: "+textFieldInicial.getText()+"-"+textFieldfinal.getText()+"\nNombre\t\tCantidad\t\tPrecio Vendido\t\tFecha\t\tHora\t\tUtilidad\n");
					for(String i:d1) {
						du="";
						String [] xd=i.split("/");
						for(int x=0;x<6;x++) {
							du=du+xd[x]+"\t\t";
						}
						textArea.append(du+"\n");
					}
					double total=0,total1=0;
					for(Venta i:Main.regVentas) {
						for(ProductoVendido j:i.getProd()) {
							total=total+j.getUtilidad()+j.getCantidad();
							total1=total1+j.getPrecioVendido()*j.getCantidad();
						}
					}
					textArea.append("\nTotal Utilidad: "+total);
					textArea.append("\nTotal Vendido: "+total1);
				}else {
					try {
					    String[] datos = textFieldInicial.getText().split("/");
					    int d = Integer.parseInt(datos[0]);
					    int m = Integer.parseInt(datos[1]);
					    int a = Integer.parseInt(datos[2]);
					    if (a > 100) {
					        di = LocalDate.of(a, m, d);
					    } else {
					        a = a + 2000;
					        di = LocalDate.of(a, m, d);
					    }
					} catch (NumberFormatException es) {
					    // Aquí manejas la excepción
					    JOptionPane.showMessageDialog(null, "Error en colocar la fecha, debe usar el formato: (dd/mm/aa)");
					    // Opcionalmente, puedes mostrar un mensaje de error en una ventana de diálogo o hacer otra acción apropiada.
					}
					
				
							try {
								d1=Main.registroDia(di);
							} catch (SQLException e1) {
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}
					textArea.setText("Registro del dia: "+textFieldInicial.getText()+"\nNombre\t\tCantidad\t\tPrecio Vendido\t\tFecha\t\tHora\t\tUtilidad\n");
					for(String i:d1) {
						du="";
						String [] xd=i.split("/");
						for(int x=0;x<6;x++) {
							du=du+xd[x]+"\t\t";
						}
						textArea.append(du+"\n");
					}
					double total=0,total1=0;
					for(Venta i:Main.regVentas) {
						for(ProductoVendido j:i.getProd()) {
							total=total+j.getUtilidad()*j.getCantidad();
							total1=total1+j.getPrecioVendido()*j.getCantidad();
						}
					}
					textArea.append("\nTotal Utilidad: "+total);
					textArea.append("\nTotal Vendido: "+total1);
				}
			} 
		});
		btnBuscar.setFont(new Font(Font.SERIF, Font.BOLD, 16));
		btnBuscar.setBounds(892, 100, 98, 21);
		contentPane.add(btnBuscar);
		
		JButton btnLimpiar = new JButton("Limpiar");
		btnLimpiar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textFieldfinal.setText("");
				textFieldInicial.setText("");
			}
		});
		btnLimpiar.setFont(new Font(Font.SERIF, Font.BOLD, 16));
		btnLimpiar.setBounds(892, 139, 98, 21);
		contentPane.add(btnLimpiar);
		
		JButton btnVolver = new JButton("Volver");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnVolver.setFont(new Font(Font.SERIF, Font.BOLD, 16));
		btnVolver.setBounds(10, 635, 98, 21);
		contentPane.add(btnVolver);
		
		JButton btnImprimir = new JButton("Imprimir");
		btnImprimir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textArea.setText("Registro del dia: "+textFieldInicial.getText()+"\nNombre\t\tCantidad\t\tPrecio Vendido\t\tFecha\t\tHora\t\tUtilidad\n");
				Document document = new Document();
       		 String[] columnNames = {"Producto", "Cantidad","Precio Vendido","Fecha","Hora","Utilidad"};
       		 double ut=0;
				for(String i:d1) {
					textArea.append(i+"\n");
				}
				double total=0,total1=0;
				for(Venta i:Main.regVentas) {
					for(ProductoVendido j:i.getProd()) {
						total=total+j.getUtilidad()*j.getCantidad();
						total1=total1+j.getPrecioVendido()*j.getCantidad();
					}
				}
				textArea.append("\nTotal Utilidad: "+total);
				textArea.append("\nTotal Vendido: "+total1);
				 try {
     	            // Crear el archivo de salida
     	            FileOutputStream fos = null;
					int ic=0;
					 String nombreArchivo = "Registro"+ic+".pdf";

				        // Verificar si el archivo ya existe
						File archivo = new File(nombreArchivo);;
				        while (archivo.exists()) {
				        	nombreArchivo = "Registro"+ic+".pdf";
				        archivo= new File(nombreArchivo);
				        ic++;
				        }
     	           
													
     	           fos = new FileOutputStream(nombreArchivo);
     	            // Crear el escritor RTF
     	            PdfWriter.getInstance(document, fos);

     	            // Abrir el documento
     	            document.open();

     	            // Crear la tabla y establecer las columnas
     	          
     	            com.itextpdf.text.pdf.PdfPTable table = new com.itextpdf.text.pdf.PdfPTable(6);

     	            
     	            // Agregar los encabezados de columna a la tabla
     	            for (int i = 0; i < 6; i++) {
     	            	table.addCell(columnNames[i]);
     	            }
     	           String du=null;
     	           for(String i:d1) {
     	        	  String [] xd=i.split("/");
						for(int x=0;x<6;x++) {
							table.addCell(xd[x]);
						}
						
					}
     	            // Agregar los datos de la tabla a la tabla PDF
     	           
     	            document.add(new Paragraph("Datos de Venta: \nFecha: "+textFieldInicial.getText()+"-"+textFieldfinal.getText()));
     	            // Agregar la tabla al documento
     	            document.add(table);
     	            document.add(new Paragraph("Total Utilidad: "+total));
     	            
     	            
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
		btnImprimir.setFont(new Font(Font.SERIF, Font.BOLD, 16));
		btnImprimir.setBounds(903, 636, 98, 21);
		contentPane.add(btnImprimir);
		
		
	}
}
