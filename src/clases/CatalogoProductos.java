package clases;

import java.util.List;

public class CatalogoProductos {
	private List<Producto> productos = List.of(
			new Producto("2737213237","ROCKLETS CHOCOLATE 120 GRS",5290),
			new Producto("7123213812","MANTECOL 253 GRS",5500),
			new Producto("8127831823","PAN DULCE BETULAR PATISSERIE",56000),
			new Producto("1927718214","SIDRA DEL VALLE 720 ML",3700),
			new Producto("4721812312","PAN DULCE DON SATUR SIN FRUTAS",2719.6f)
		);
	
	 public Producto buscarPorCodigo(String codigo) {
	        for (Producto p : productos) {
	            if (p.getCodigo().equals(codigo))
	                return p;
	        }
	        return null;
	    }
	 
	 public List<Producto> getProductos() {
	        return productos;
	    }
}
