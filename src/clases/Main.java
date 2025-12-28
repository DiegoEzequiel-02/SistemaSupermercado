package clases;

import visual.Ventana;

public class Main {
	public static void main(String[] args) {
		Pago p = new Pago();
		CatalogoProductos cp = new CatalogoProductos();
		new Ventana(p,cp);
	}
}
