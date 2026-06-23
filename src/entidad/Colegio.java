package entidad;

import java.time.LocalDate;

public class Colegio {

	private int idcolegio;
	private String nombre;
	private String ruc;
	private String direccion;
	private LocalDate fecha_Creacion;
	private String distrito;
	private int cantidad_Alumnos;
	private int estado;

	public int getIdcolegio() {
		return idcolegio;
	}

	public void setIdcolegio(int idcolegio) {
		this.idcolegio = idcolegio;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getRuc() {
		return ruc;
	}

	public void setRuc(String ruc) {
		this.ruc = ruc;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public LocalDate getFecha_Creacion() {
		return fecha_Creacion;
	}

	public void setFecha_Creacion(LocalDate fecha_Creacion) {
		this.fecha_Creacion = fecha_Creacion;
	}

	public String getDistrito() {
		return distrito;
	}

	public void setDistrito(String distrito) {
		this.distrito = distrito;
	}

	public int getCantidad_Alumnos() {
		return cantidad_Alumnos;
	}

	public void setCantidad_Alumnos(int cantidad_Alumnos) {
		this.cantidad_Alumnos = cantidad_Alumnos;
	}

	public int getEstado() {
		return estado;
	}

	public void setEstado(int estado) {
		this.estado = estado;
	}
}