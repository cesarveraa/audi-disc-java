package poo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

public class Venta {
	private ArrayList<ProductoVendido> prod=new ArrayList<>();
	private double totalPagado,totalCancelado;
	private String metodo;
	private LocalDate fecha;
	private LocalTime hora;
	private boolean estado;
	public Venta(ArrayList<ProductoVendido> prod, double totalPagado, double totalCancelado,
			String metodo, LocalDate fecha, LocalTime hora, boolean estado) {
		
		this.prod = prod;
		BigDecimal bd = new BigDecimal(totalPagado);
        bd = bd.setScale(2, RoundingMode.HALF_UP); // Redondeo a dos decimales

        double numeroRedondeado = bd.doubleValue();
		this.totalPagado = numeroRedondeado;
		bd = new BigDecimal(totalCancelado);
        bd = bd.setScale(2, RoundingMode.HALF_UP); // Redondeo a dos decimales

        numeroRedondeado = bd.doubleValue();
		this.totalCancelado = numeroRedondeado;
		
		this.metodo = metodo;
		this.fecha = fecha;
		this.hora = hora;
		this.estado = estado;
	}
	public ArrayList<ProductoVendido> getProd() {
		return prod;
	}
	public void setProd(ArrayList<ProductoVendido> prod) {
		this.prod = prod;
	}
	public double getTotalPagado() {
		return totalPagado;
	}
	public void setTotalPagado(double totalPagado) {
		this.totalPagado = totalPagado;
	}
	public double getTotalCancelado() {
		return totalCancelado;
	}
	public void setTotalCancelado(double totalCancelado) {
		this.totalCancelado = totalCancelado;
	}
	
	public String getMetodo() {
		return metodo;
	}
	public void setMetodo(String metodo) {
		this.metodo = metodo;
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	public LocalTime getHora() {
		return hora;
	}
	public void setHora(LocalTime hora) {
		this.hora = hora;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	
	public double getUtilidad() {
		double d=0;
		for(ProductoVendido i: prod) {
			d=d+i.getUtilidad();
		}
		return d;
	}
}
