package clases;

public class ItemCompra {
	private Producto producto;
	private int cantidad;
	private float precioUnitario;
	
	public ItemCompra(Producto producto, int cantidad) {
		super();
		this.producto = producto;
		this.cantidad = cantidad;
		this.precioUnitario = producto.getUnitario();
	}

	public Producto getProducto() {
		return producto;
	}

	public int getCantidad() {
		return cantidad;
	}

	public float getSubtotal() {
		return cantidad * precioUnitario;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public float getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(float precioUnitario) {
		this.precioUnitario = precioUnitario;
	}
}
