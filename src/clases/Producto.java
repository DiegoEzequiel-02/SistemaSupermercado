package clases;

public class Producto {
	private String codigo;
	private String descripcion;
	private float unitario;
		
	public Producto(String codigo,String descripcion, float unitario) {
		this.codigo = codigo;
		this.descripcion = descripcion;
		this.unitario = unitario;
	}

	public float getUnitario() {
		return unitario;
	}

	public void setUnitario(float unitario) {
		this.unitario = unitario;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
}
