package poo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Main {
	public static ArrayList<Producto> inv=new ArrayList<Producto>();
	public static ArrayList<Venta> ventasHoy=new ArrayList<Venta>();
	public static ArrayList<Venta> regVentas=new ArrayList<Venta>();
	public static void main(String[] args) {
		try {
			lecturaInventario();
			lecturaVentas();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		
		MenuPrincipal menu =new MenuPrincipal();
		menu.setVisible(true);
		
		
	}
	public static void reiniciar() throws SQLException{
		ventasHoy.clear();
		try {
			//lecturaInventario();
			lecturaVentas();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void lecturaVentas() throws SQLException{
		ventasHoy.clear();
		Conexion con=new Conexion();
		Venta v= null; 
		Connection conexion = con.getConexionPostgres();
		LocalDate d=LocalDate.now();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select * from venta where fecha ='"+d+"' and estado='"+true+"'");
		while (rs.next()) {
			v=new Venta(productos(rs.getInt(1)),rs.getDouble(5),rs.getDouble(6),rs.getString(4),rs.getDate(2).toLocalDate(),rs.getTime(3).toLocalTime(),rs.getBoolean(7));
					//System.out.println(rs.getLong(1)+", "+rs.getString(2)+", "+rs.getLong(3)+", "+rs.getDouble(4)+", "+rs.getDouble(5));
			ventasHoy.add(v);
			System.out.println("nomb: "+v.getHora()+"hora "+v.isEstado());
			//System.out.println(rs.getLong(1)+", "+);
		}
		conexion.close();
	}
	public static ArrayList<ProductoVendido> productos(int d)throws SQLException{
		ArrayList<ProductoVendido> productos= new ArrayList<>();
		Conexion con=new Conexion();
		ProductoVendido v =null;
		Connection conexion = con.getConexionPostgres();
		//LocalDate d=LocalDate.now();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select a.producto,b.cantidad,a.preciocompra,a.precioventa,b.preciovendido from producto a, productovendido b, ventaproducto c, venta d where d.cv = c.venta_cv and c.productovendido_cpro=b.cpro and b.producto_cpro=a.cpro and d.cv ='"+d+"'");
		while (rs.next()) {
			v=new ProductoVendido(rs.getString(1),rs.getInt(2),rs.getDouble(3),rs.getDouble(4),rs.getDouble(5));
					
			productos.add(v);
			//System.out.println(rs.getLong(1)+", "+);
		}
		conexion.close();
		return productos;
	}
	public static void registrarProductos(ArrayList<ProductoVendido> pr,int u) throws SQLException {
		Conexion con=new Conexion();
		int ultimo=0;
		Connection conexion = con.getConexionPostgres();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select * from productovendido ");
		while (rs.next()) {
			//System.out.println(rs.getLong(1)+", "+rs.getString(2)+", "+rs.getLong(3)+", "+rs.getDouble(4)+", "+rs.getDouble(5));
			
			ultimo=(int) rs.getLong(1);
			
		}
		ultimo++;
		conexion.close();
		int producto=0;
		for(ProductoVendido i:pr) {
			producto=0;
			for(Producto j:inv) {
				
				if(j.isEstado()) {
					if(j.getNombre().equals(i.getNombre())) {
						
						j.setCantidad(j.getCantidad()-i.getCantidad());
						producto=obtenerProducto(j.getNombre());
						actualizarBD(j,producto);
						insertarProductoVendido(i,ultimo,producto);
					}
				}
				
			}
			reg(ultimo,u);
			ultimo++; 
		}
		
	}
	public static int obtenerProducto(String D) throws SQLException{
		Conexion con=new Conexion();
		Connection conexion = con.getConexionPostgres();
		int sd=0;
		java.sql.Statement s= conexion.createStatement();
		System.out.println("obtenerproducto: "+ D);
		ResultSet rs=  s.executeQuery("select cpro from producto where producto='"+D+"'  and estado ='"+true+"'");
		while (rs.next()) {
			sd=rs.getInt(1);
		}
		conexion.close();
		System.out.println("obtenerproducto: "+sd);
		return sd;
	}
	public static void actualizarBD(Producto pr,int d) throws SQLException{
		Conexion con=new Conexion();
		Connection conexion = (Connection) con.getConexionPostgres();
		//int cod = Integer.parseInt(JOptionPane.showInputDialog("Codigo del cliente a actualizar"));
		//JOptionPane.showMessageDialog(null, "Para mantener un dato, escribalo de la misma manera de antes");
		//String nnombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre");
		//String nnzona = JOptionPane.showInputDialog("Ingrese la nueva zona");
		PreparedStatement s;
		String query="update producto set cantidad=? where cpro = ?";		
		
		try {
			s=(PreparedStatement) conexion.prepareStatement(query);
			
			
			s.setInt(1, pr.getCantidad());
			
			s.setInt(2, d);
			s.executeUpdate();
			System.out.println("Cliente "+d+" modificado correctamente");
		} catch (SQLException e) {
			System.err.println(e);
		}
		conexion.close();
	}
	public static void reg(int ultimo,int u) throws SQLException{
		Conexion con=new Conexion();
		int ultimo1=0;
		Connection conexion = con.getConexionPostgres();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select * from ventaproducto ");
		while (rs.next()) {
			//System.out.println(rs.getLong(1)+", "+rs.getString(2)+", "+rs.getLong(3)+", "+rs.getDouble(4)+", "+rs.getDouble(5));
			ultimo1=(int) rs.getLong(1);
		}
		ultimo1++;
		conexion.close();
		ulreg(ultimo1,ultimo,u);
		System.out.println("codigo"+ultimo1+"productovendido"+ultimo+"venta"+u);
		
		
	}
	public static void ulreg(int ultimo1,int ultimo, int u) throws SQLException{
		Conexion con=new Conexion();
		Connection conexion = (Connection) con.getConexionPostgres();
		PreparedStatement s2;
		
		String query="insert into ventaproducto"
				+ "(cve, productovendido_cpro,venta_cv) values "
				+ "(?,?,?)";
		try {
			s2=(PreparedStatement) conexion.prepareStatement(query);
			s2.setInt(1, ultimo1);
			s2.setInt(2, ultimo);
			s2.setInt(3, u);
			
			s2.executeUpdate();
			System.out.println("Datos ingresados correctamente");
			
		} catch (SQLException e) {
			
			System.out.println("VentaProducto"+e.getMessage());
		}
		conexion.close();
		System.out.println("Datos ingresados correctamente");
	}
	public static void insertarProductoVendido(ProductoVendido pr, int ultimo, int producto) throws SQLException{
		Conexion con=new Conexion();
		Connection conexion = (Connection) con.getConexionPostgres();
		PreparedStatement s;
		
		String query="insert into productovendido"
				+ "(cpro, cantidad,preciovendido,utilidad,producto_cpro) values "
				+ "(?,?,?,?,?)";
		try {
			s=(PreparedStatement) conexion.prepareStatement(query);
			s.setInt(1, ultimo);
			s.setInt(2, pr.getCantidad());
			s.setDouble(3, pr.getPrecioVendido());
			s.setDouble(4, pr.getUtilidad());
			s.setInt(5, producto);
			s.executeUpdate();
			System.out.println("Datos ingresados correctamente");
			
		} catch (SQLException e) {
			System.out.println("Productovendido"+e.getMessage());
		}
		conexion.close();
		System.out.println("Datos ingresados correctamente");
	}
	public static void registrarVenta(Venta v) {
		ventasHoy.add(v);
		for(Venta i:ventasHoy) {
			System.out.println("Venta: "+i.getHora());
			for(ProductoVendido j: i.getProd()) {
				
				System.out.println(j.getNombre());
			}
		}
		int ultimaVenta=0;
		ArrayList<ProductoVendido> productosVenta =v.getProd();
		//System.out.println("Mregvent: "+productosVenta.get(0).getNombre());
		try {
			ultimaVenta=venta(v);
			registrarProductos(productosVenta,ultimaVenta);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	public static int venta(Venta v)throws SQLException {
		Conexion con=new Conexion();
		int ultimo=0,max=0;
		Connection conexion = con.getConexionPostgres();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select * from venta ");
		
		while (rs.next()) {
			//System.out.println(rs.getLong(1)+", "+rs.getString(2)+", "+rs.getLong(3)+", "+rs.getDouble(4)+", "+rs.getDouble(5));
			
			ultimo=(int) rs.getLong(1);
			System.out.println(" dfd "+ultimo);
			if(ultimo>max) {
				max=ultimo;
			}
		}
		max++;
		conexion.close();
		regVenta(v,max);
		return max;
	}
	public static int ultimaVenta()throws SQLException {
		Conexion con=new Conexion();
		int ultimo=0,max=0;
		Connection conexion = con.getConexionPostgres();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select * from venta ");
		
		while (rs.next()) {
			//System.out.println(rs.getLong(1)+", "+rs.getString(2)+", "+rs.getLong(3)+", "+rs.getDouble(4)+", "+rs.getDouble(5));
			
			ultimo=(int) rs.getLong(1);
			System.out.println(" dfd "+ultimo);
			if(ultimo>max) {
				max=ultimo;
			}
		}
		max++;
		conexion.close();
		
		return max;
	}
	public static int ultimoProducto()throws SQLException {
		Conexion con=new Conexion();
		int ultimo=0,max=0;
		Connection conexion = con.getConexionPostgres();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select * from producto ");
		
		while (rs.next()) {
			//System.out.println(rs.getLong(1)+", "+rs.getString(2)+", "+rs.getLong(3)+", "+rs.getDouble(4)+", "+rs.getDouble(5));
			
			ultimo=(int) rs.getLong(1);
			System.out.println(" dfd "+ultimo);
			if(ultimo>max) {
				max=ultimo;
			}
		}
		max++;
		conexion.close();
		
		return max;
	}
	public static void regVenta(Venta v,int ultimo)throws SQLException {
		Conexion con=new Conexion();
		Connection conexion = (Connection) con.getConexionPostgres();
		PreparedStatement s;
		
		String query="insert into venta"
				+ "(cv, fecha,hora,metodo,total,pago,estado) values "
				+ "(?,?,?,?,?,?,?)";
		try {
			s=(PreparedStatement) conexion.prepareStatement(query);
			s.setInt(1, ultimo);
			s.setDate(2, java.sql.Date.valueOf(v.getFecha()));
			s.setTime(3,java.sql.Time.valueOf(v.getHora()));
			s.setString(4, v.getMetodo());
			s.setDouble(5, v.getTotalPagado());
			s.setDouble(6, v.getTotalCancelado());
			s.setBoolean(7, true);
			s.executeUpdate();
			System.out.println("Datos ingresados correctamente");
			
		} catch (SQLException e) {
			System.out.println("Venta"+e.getMessage());
		}
		conexion.close();
		System.out.println("Datos ingresados correctamente");
	}
	public static void lecturaInventario() throws SQLException {
		inv.clear();
		Conexion con=new Conexion();
		Producto pr=null;
		Connection conexion = con.getConexionPostgres();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select * from producto where estado ='"+true+"'");
		while (rs.next()) {
			pr=new Producto(rs.getString(2),rs.getInt(3), rs.getDouble(4), rs.getDouble(5),rs.getBoolean(6));
			inv.add(pr);
			//System.out.println(rs.getLong(1)+", "+);
		}
		conexion.close();
	}
	public static void lectura() throws SQLException {
		Conexion con=new Conexion();
		Connection conexion = con.getConexionPostgres();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select * from producto ");
		while (rs.next()) {
			System.out.println(rs.getLong(1)+", "+rs.getString(2)+", "+rs.getLong(3)+", "+rs.getDouble(4)+", "+rs.getDouble(5));
		}
		conexion.close();
	}
	public static void agregar(Producto pr) {
		inv.add(pr);
		try {
			insertar(pr);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void insertar(Producto pr)throws SQLException{
		int ultimo=ultimoProducto();
		Conexion con=new Conexion();
		Connection conexion = (Connection) con.getConexionPostgres();
		PreparedStatement s;
		
		String query="insert into producto"
				+ "(cpro, producto, cantidad,preciocompra,precioventa,estado) values "
				+ "(?,?,?,?,?,?)";
		try {
			s=(PreparedStatement) conexion.prepareStatement(query);
			s.setInt(1, ultimo);
			s.setString(2, pr.getNombre());
			s.setInt(3, pr.getCantidad());
			s.setDouble(4, pr.getPrecioCompra());
			s.setDouble(5, pr.getPrecioVenta());
			s.setBoolean(6, true);
			s.executeUpdate();
			System.out.println("Datos ingresados correctamente");
			
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		conexion.close();
		System.out.println("Datos ingresados correctamente");
	}
	public static void eliminar(Producto pr)throws SQLException{
		Conexion con=new Conexion();
		Connection conexion = (Connection) con.getConexionPostgres();
		//int cod = Integer.parseInt(JOptionPane.showInputDialog("Codigo del cliente a actualizar"));
		//JOptionPane.showMessageDialog(null, "Para mantener un dato, escribalo de la misma manera de antes");
		//String nnombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre");
		//String nnzona = JOptionPane.showInputDialog("Ingrese la nueva zona");
		PreparedStatement s;
		String query="update producto set  producto = ?,cantidad=?,preciocompra = ?, precioventa = ?,estado=?   where cpro = ?";		
		int cod=0;
		for(Producto id:inv) {
			if(id.isEstado()) {
				if(id.getNombre().equals(pr.getNombre())) {
					//System.out.println("dfsdfd");
					cod=obtenerProducto(id.getNombre());;
					id.setEstado(false);
				}
			}
		}
		try {
			s=(PreparedStatement) conexion.prepareStatement(query);
			
			s.setString(1, pr.getNombre());
			s.setInt(2, pr.getCantidad());
			s.setDouble(3, pr.getPrecioCompra());
			s.setDouble(4, pr.getPrecioVenta());
			s.setBoolean(5, false);
			s.setInt(6, cod);
			s.executeUpdate();
			System.out.println("Cliente "+cod+" modificado correctamente");
		} catch (SQLException e) {
			System.err.println(e);
		}
		conexion.close();
	}
	public static void registraVentaAct(Venta venta2, Venta venta1)throws SQLException{
		eliminarVenta(venta1);
		registrarVenta(venta2);
		reiniciar();
	}
	public static void eliminarVenta(Venta v)throws SQLException{
		Conexion con=new Conexion();
		Connection conexion = (Connection) con.getConexionPostgres();
		//int cod = Integer.parseInt(JOptionPane.showInputDialog("Codigo del cliente a actualizar"));
		//JOptionPane.showMessageDialog(null, "Para mantener un dato, escribalo de la misma manera de antes");
		//String nnombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre");
		//String nnzona = JOptionPane.showInputDialog("Ingrese la nueva zona");
		PreparedStatement s;
		String query="update venta set  fecha = ?,hora=?,metodo = ?, total = ?,pago=?,estado=?   where cv = ?";		
		int cod=0;
		for(Venta id: ventasHoy) {
			if(id.isEstado()) {
				if(id.getHora().equals(v.getHora())) {
					id.setEstado(false);
				}
			}
		}
		Producto pd=null;
		for(ProductoVendido is:v.getProd()) {
			for(Producto ij:inv) {
				if(is.getNombre().equals(ij.getNombre())) {
					System.out.println("actualizar:  "+ij.getNombre());
					pd=new Producto(ij.getNombre(), (ij.getCantidad()+obtenerCantidadVenta(is.getNombre(),v.getFecha(),v.getHora())), ij.getPrecioCompra(), ij.getPrecioVenta(), true);
					System.out.println("Actualizar: "+(ij.getCantidad()+is.getCantidad()));
					System.out.println("producto1: "+ij.getCantidad());
					System.out.println("producto2: "+is.getCantidad());
					actualizar(ij, pd);
				}
			}
		}
		cod=encontrarCod(v);
		try {
			s=(PreparedStatement) conexion.prepareStatement(query);
			
			s.setDate(1, java.sql.Date.valueOf(v.getFecha()));
			s.setTime(2,java.sql.Time.valueOf(v.getHora()));
			s.setString(3, v.getMetodo());
			s.setDouble(4, v.getTotalPagado());
			s.setDouble(5, v.getTotalCancelado());
			s.setBoolean(6, false);
			s.setInt(7, cod);
			s.executeUpdate();
			System.out.println("Cliente "+cod+" modificado correctamente");
		} catch (SQLException e) {
			System.err.println(e);
		}
		conexion.close();
	}
	public static int obtenerCantidadVenta(String nombre, LocalDate d,LocalTime h)throws SQLException{
		int cod=0;
		Conexion con=new Conexion();
		Connection conexion = con.getConexionPostgres();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select distinct a.cantidad from productovendido a, producto b, venta c, ventaproducto d where a.producto_cpro=b.cpro and a.cpro=d.productovendido_cpro and c.cv=d.venta_cv and c.fecha='"+java.sql.Date.valueOf(d)+"'and c.hora='"+java.sql.Time.valueOf(h)+"'and b.producto='"+nombre+"'and c.estado='"+true+"'");
		
		while (rs.next()) {
			cod= rs.getInt(1);
		}
		conexion.close();
		return cod;
	}
	public static ArrayList<String> registroDias(LocalDate di,LocalDate df)throws SQLException{
		regVentas.clear();
		Conexion con=new Conexion();
		Venta v= null; 
		Connection conexion = con.getConexionPostgres();
	//	LocalDate d=LocalDate.now();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select * from venta where fecha between '"+di+"' and '"+df+"' and estado ='"+true+"'");
		while (rs.next()) {
			v=new Venta(productos(rs.getInt(1)),rs.getDouble(5),rs.getDouble(6),rs.getString(4),rs.getDate(2).toLocalDate(),rs.getTime(3).toLocalTime(),rs.getBoolean(7));
					//System.out.println(rs.getLong(1)+", "+rs.getString(2)+", "+rs.getLong(3)+", "+rs.getDouble(4)+", "+rs.getDouble(5));
			regVentas.add(v);
			//System.out.println("nomb: "+v.getHora()+"hora "+v.isEstado());
			//System.out.println(rs.getLong(1)+", "+);
		}
		conexion.close();
		ArrayList<String> ven=new ArrayList<String>();
		String ventas="";
		for(Venta i:regVentas) {
			ventas="";
			for(ProductoVendido j: i.getProd()) {
				ventas=j.getNombre()+"/"+j.getCantidad()+"/"+j.getPrecioVendido()+"/"+i.getFecha()+"/"+i.getHora()+"/"+j.getUtilidad();
				ven.add(ventas);
			}
		}
		return ven;
	}
	public static ArrayList<String> registroDia(LocalDate di)throws SQLException{
		regVentas.clear();
		Conexion con=new Conexion();
		Venta v= null; 
		Connection conexion = con.getConexionPostgres();
	//	LocalDate d=LocalDate.now();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select * from venta where fecha ='"+di+"'and estado ='"+true+"'");
		while (rs.next()) {
			v=new Venta(productos(rs.getInt(1)),rs.getDouble(5),rs.getDouble(6),rs.getString(4),rs.getDate(2).toLocalDate(),rs.getTime(3).toLocalTime(),rs.getBoolean(7));
					//System.out.println(rs.getLong(1)+", "+rs.getString(2)+", "+rs.getLong(3)+", "+rs.getDouble(4)+", "+rs.getDouble(5));
			regVentas.add(v);
			//System.out.println("nomb: "+v.getHora()+"hora "+v.isEstado());
			//System.out.println(rs.getLong(1)+", "+);
		}
		conexion.close();
		ArrayList<String> ven=new ArrayList<String>();
		String ventas="";
		for(Venta i:regVentas) {
			ventas="";
			for(ProductoVendido j: i.getProd()) {
				ventas=j.getNombre()+"/"+j.getCantidad()+"/"+j.getPrecioVendido()+"/"+i.getFecha()+"/"+i.getHora()+"/"+j.getUtilidad();
				ven.add(ventas);
			}
		}
		return ven;
	}
	
	public static int encontrarCod(Venta v)throws SQLException{
		int cod=0;
		Conexion con=new Conexion();
		Connection conexion = con.getConexionPostgres();
		java.sql.Statement s= conexion.createStatement();
		ResultSet rs=  s.executeQuery("select a.cv from venta a where a.fecha= '"+java.sql.Date.valueOf(v.getFecha())+"'and a.hora='"+java.sql.Time.valueOf(v.getHora())+"'");
		
		while (rs.next()) {
			cod= rs.getInt(1);
		}
		conexion.close();
		return cod;
	}
	public static void actualizar(Producto pr,Producto pr2)throws SQLException{
		Conexion con=new Conexion();
		Connection conexion = (Connection) con.getConexionPostgres();
		//int cod = Integer.parseInt(JOptionPane.showInputDialog("Codigo del cliente a actualizar"));
		//JOptionPane.showMessageDialog(null, "Para mantener un dato, escribalo de la misma manera de antes");
		//String nnombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre");
		//String nnzona = JOptionPane.showInputDialog("Ingrese la nueva zona");
		PreparedStatement s;
		String query="update producto set  producto = ?,cantidad=?,preciocompra = ?, precioventa = ?,estado=?   where cpro = ?";		
		int cod=0;
		for(Producto id:inv) {
			if(id.isEstado()) {
				if(id.getNombre().equals(pr.getNombre())) {
					//System.out.println("dfsdfd");
					cod=obtenerProducto(id.getNombre());;
					id.setNombre(pr2.getNombre());
					id.setCantidad(pr2.getCantidad());
					id.setEstado(pr2.isEstado());
					id.setPrecioCompra(pr2.getPrecioCompra());
					id.setPrecioVenta(pr2.getPrecioVenta());
					
					//id.setEstado(false);
				}
				
			}
			//i++;
		}
		
		try {
			s=(PreparedStatement) conexion.prepareStatement(query);
			
			s.setString(1, pr2.getNombre());
			s.setInt(2, pr2.getCantidad());
			s.setDouble(3, pr2.getPrecioCompra());
			s.setDouble(4, pr2.getPrecioVenta());
			s.setBoolean(5, true);
			s.setInt(6, cod);
			s.executeUpdate();
			
			System.out.println("Cliente "+cod+" modificado correctamente");
		} catch (SQLException e) {
			System.err.println(e);
		}
		conexion.close();
		System.out.println("dfd");
		//lecturaInventario();
	}
	public static ArrayList<Producto> buscar(String d) {
		int c=d.length(),j=0,cont=0;
		ArrayList<Producto> res=new ArrayList<>();
		for(Producto i:inv) {
			if(i.isEstado()) {
				j=0;
				cont=0;
				while(cont<i.getNombre().length()) {
					if(cont+d.length()<=i.getNombre().length()) {
						System.out.println(i.getNombre().substring(j,j+c));
						if(i.getNombre().toLowerCase().substring(j,j+c).equals(d.toLowerCase())) {
							res.add(i);
						}
						j++;
					}
					
					cont++;
				}
			}
			
		}
		return res;
	}
	public static ArrayList<Producto> buscar(String d,String dx) {
		int c=d.length(),j=0,cont=0;
		ArrayList<Producto> res=new ArrayList<>();
		ArrayList<Producto> resdef=new ArrayList<>();
		for(Producto i:inv) {
			if(i.isEstado()) {
				j=0;
				cont=0;
				while(cont<i.getNombre().length()) {
					if(cont+d.length()<=i.getNombre().length()) {
						System.out.println(i.getNombre().substring(j,j+c));
						if(i.getNombre().toLowerCase().substring(j,j+c).equals(d.toLowerCase())) {
							res.add(i);
						}
						j++;
					}
					
					cont++;
				}
			}
			
		}
		c=dx.length();
		cont=0;
		j=0;
		for(Producto i:res) {
			if(i.isEstado()) {
				j=0;
				cont=0;
				while(cont<i.getNombre().length()) {
					if(cont+dx.length()<=i.getNombre().length()) {
						//System.out.println(i.getNombre().substring(j,j+c));
						if(i.getNombre().toLowerCase().substring(j,j+c).equals(dx.toLowerCase())) {
							resdef.add(i);
						}
						j++;
					}
					
					cont++;
				}
			}
			
		}
		return resdef;
	}
	public static ArrayList<Venta> buscarV(String d) {
		int c=d.length(),count=0,cont=0;
		ArrayList<Venta> res=new ArrayList<>();
		for(Venta i:ventasHoy) {
			if(i.isEstado()) {
				count=0;
				cont=0;
				for(ProductoVendido j:i.getProd()) {
					while(cont<j.getNombre().length()) {
						if(cont+d.length()<=j.getNombre().length()) {
							System.out.println(j.getNombre().substring(count,count+c));
							if(j.getNombre().toLowerCase().substring(count,count+c).equals(d.toLowerCase())) {
								res.add(i);
							}
							count++;
						}
						
						cont++;
					}
				}
				
			}
			
		}
		return res;
	}
	
}
