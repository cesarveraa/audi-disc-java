package poo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;

public class ProductoVendido {
	private String nombre;
	private int cantidad;
	private double precioCompra,precioVenta,precioVendido,utilidad;
	public ProductoVendido(String nombre, int cantidad, double precioCompra, double precioVenta) {
		
		this.nombre = nombre;
		this.cantidad = cantidad;
		this.precioCompra = precioCompra;
		this.precioVenta = precioVenta;
	}
public ProductoVendido(String nombre, int cantidad, double precioCompra, double precioVenta,double precioVendido) {
		
		this.nombre = nombre;
		this.cantidad = cantidad;
		this.precioCompra = precioCompra;
		this.precioVenta = precioVenta;
		this.precioVendido=precioVendido;
		BigDecimal bd = new BigDecimal(precioVendido-precioCompra);
        bd = bd.setScale(2, RoundingMode.HALF_UP); // Redondeo a dos decimales

        double numeroRedondeado = bd.doubleValue();

		this.utilidad=numeroRedondeado;
		//return utilidad;
	}
	public double venta(double precioVendido) {
		this.precioVendido=precioVendido;
		BigDecimal bd = new BigDecimal(precioVendido-precioCompra);
        bd = bd.setScale(2, RoundingMode.HALF_UP); // Redondeo a dos decimales

        double numeroRedondeado = bd.doubleValue();

		this.utilidad=numeroRedondeado;
		
		return utilidad;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public double getPrecioCompra() {
		return precioCompra;
	}
	public void setPrecioCompra(double precioCompra) {
		this.precioCompra = precioCompra;
	}
	public double getPrecioVenta() {
		return precioVenta;
	}
	public void setPrecioVenta(double precioVenta) {
		this.precioVenta = precioVenta;
	}
	public double getPrecioVendido() {
		return precioVendido;
	}
	public void setPrecioVendido(double precioVendido) {
		this.precioVendido = precioVendido;
	}
	public double getUtilidad() {
		return utilidad;
	}
	public void setUtilidad(double utilidad) {
		this.utilidad = utilidad;
	}

}
