package poo;

import java.awt.EventQueue;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class MenuPrincipal extends JFrame {

    private JPanel contentPane;

    
    public MenuPrincipal() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setBounds(100, 100, 1190, 669);
        contentPane = new JPanel();
        contentPane.setBackground(Color.WHITE);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new GridLayout(2, 0, 0, 0));
        
        JPanel panelTitulo = new JPanel();
        contentPane.add(panelTitulo);
        panelTitulo.setLayout(new GridLayout(0, 2, 0, 0));
        
        JPanel panelLogo = new JPanel();
        panelLogo.setBackground(Color.WHITE);
        panelTitulo.add(panelLogo);
        
        JPanel paneltit = new JPanel();
        paneltit.setBackground(Color.WHITE);
        panelTitulo.add(paneltit);
        paneltit.setLayout(null);
        
        JLabel lblTitulo = new JLabel("Audi Disc");
        lblTitulo.setBounds(125, 182, 299, 62);
        lblTitulo.setFont(new Font(Font.SERIF, Font.BOLD, 53));
        paneltit.add(lblTitulo);
        
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(Color.WHITE);
        contentPane.add(panelBotones);
        panelBotones.setLayout(null);
        
        JButton btnInventario = new JButton("Inventario");
        btnInventario.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		Inventario  inv=new Inventario();
        		inv.setVisible(true);
        	}
        });
        btnInventario.setFont(new Font(Font.SERIF, Font.BOLD, 24));
        btnInventario.setBounds(717, 10, 257, 37);
        panelBotones.add(btnInventario);
        
        JButton btnVentas = new JButton("Ventas");
        btnVentas.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		try {
        			
					Main.reiniciar();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
        		Ventas ven=new Ventas();
        		ven.setVisible(true);
        	}
        });
        btnVentas.setFont(new Font(Font.SERIF, Font.BOLD, 24));
        btnVentas.setBounds(717, 90, 257, 37);
        panelBotones.add(btnVentas);
        
        JButton btnRegistros = new JButton("Registros");
        btnRegistros.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		Registros reg =new Registros();
        		reg.setVisible(true);
        	}
        });
        btnRegistros.setFont(new Font(Font.SERIF, Font.BOLD, 24));
        btnRegistros.setBounds(717, 180, 257, 37);
        panelBotones.add(btnRegistros);
        
        JLabel label1 = new JLabel();
        
        // Cargar la imagen desde un archivo
        ImageIcon imageIcon = new ImageIcon("AudiDisc.jpg");
        panelLogo.setLayout(new BorderLayout(0, 0));
        
        // Establecer la imagen en la etiqueta
        label1.setIcon(imageIcon);
        
        // Agregar la etiqueta al panelLogo
        panelLogo.add(label1, BorderLayout.EAST);
        
        
    }
}
