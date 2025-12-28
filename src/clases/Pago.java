package clases;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Pago {
	
	private List <ItemCompra> listaCompras = new ArrayList<>();
	private float porcentajeAjuste;
	
	public void agregarACompra(Producto p, int cantidad) {
		listaCompras.add(new ItemCompra(p,cantidad));
	}
	
	public void sacarDeCompra(int index) {
		listaCompras.remove(index);
	}
	
	public List<ItemCompra> getListaCompras(){
		return listaCompras;
	}
	
	public void limpiarCompra() {
	    listaCompras.clear();
	}


	public void crearRecibo() {
		 DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
		 String archivo = "ticket_" + LocalDateTime.now().format(formato) + ".txt";
		
		try (FileWriter fw = new FileWriter(archivo)){
			 fw.write("========Supermerk2========\n");
			 fw.write("Fecha: " + LocalDateTime.now() + "\n\n");
			 for(ItemCompra item: listaCompras) {
				 fw.write(String.format(
			                "%-25s x%d  $%.2f \n",
			                item.getProducto().getDescripcion(),
			                item.getCantidad(),
			                item.getPrecioUnitario()
						 ));			 
				 }
			 
			 fw.write("\n-----------------------------\n");
			 if(getPorcentajeAjuste() > 0)
				 fw.write(String.format("Recargo: %.2f%%\n",getPorcentajeAjuste()));
			 else
				 fw.write(String.format("Descuento: %.2f%%\n",getPorcentajeAjuste()));
		     fw.write(String.format("TOTAL: $ %.2f\n", calcularTotal()));
		     fw.write("=============================\n");
		        
		}catch(IOException ex){
			System.err.println("Error al escribir el archivo: " + ex.getMessage());
		}
	}
	
	public void aplicarDescuento(float porcentaje) {
        this.porcentajeAjuste = -porcentaje;
    }

    public void aplicarRecargo(float porcentaje) {
        this.porcentajeAjuste = porcentaje;
    }
    
    public float getSubtotal() {
        float total = 0;
        for (ItemCompra i : listaCompras) {
            total += i.getSubtotal();
        }
        return total;
    }
    
    public float getAjuste() {
        return getSubtotal() * porcentajeAjuste / 100;
    }
    
    public float calcularTotal() {
        return getSubtotal() + getAjuste();
    }

    public float getPorcentajeAjuste() {
        return porcentajeAjuste;
    }
}
