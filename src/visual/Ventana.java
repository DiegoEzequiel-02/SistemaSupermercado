package visual;
import java.awt.Color;
import java.awt.Component;
import java.awt.Image;
import java.awt.Toolkit;
import java.net.URL;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

import clases.*;

public class Ventana extends JFrame{
	JPanel panel = new JPanel();
	JPanel panelMuestraProductos;
	private JTextField codigoBarrasTexto;
	private Pago pago;
	private int filaActual = 0;
	private static final int ALTO_FILA = 20;
	private static final int Y_INICIAL = 30;
	private JTextField ingresarCantidadTexto;
	private JLabel lblSubtotal;
	private JLabel lblDescuento;
	private JLabel lblTotal;
	private int filaSeleccionada = -1;

	public Ventana(Pago pago) {
		this.setSize(1115,720);
		this.setResizable(false);
		this.setTitle("Sistema de supermercado");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);
		
		Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/recursos/chango.png"));
		setIconImage(icono);
		this.pago = pago;
		
		crearPanel();
		establecerEtiquetas();
		establecerCajasTexto();
		establecerBotones();
		panelMuestraProductos();
		botonesEspeciales();
		crearPanelTotales();
		botonesPorSeccion();
		crearFooter();
		this.setVisible(true);
	}
	
	private void crearPanel() {
		panel.setLayout(null);
		panel.setBackground(Color.GRAY);
		this.getContentPane().add(panel);
	}
	
	private void crearEtiquetaMuestraProductos(String texto, int x, int y, int ancho, int alto) {
		JLabel jl = new JLabel(texto);
		jl.setBackground(Color.white);
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setOpaque(true);
		jl.setBackground(new Color(62, 133, 36));
		jl.setForeground(Color.white);
		jl.setBounds(x,y,ancho,alto);
		panelMuestraProductos.add(jl);
	}
	
	private void panelMuestraProductos() {
		panelMuestraProductos = new JPanel();
		panelMuestraProductos.setBackground(Color.white);
		panelMuestraProductos.setLayout(null);
		panelMuestraProductos.setBounds(20,130,750,250);
		
		crearEtiquetaMuestraProductos("#",0, 0, 40, 30); //id
		crearEtiquetaMuestraProductos("Código", 40,0,120,30); //codigo
		crearEtiquetaMuestraProductos("Descripción", 160,0,180,30); //desc
		crearEtiquetaMuestraProductos("Cantidad", 340,0,150,30); //cant
		crearEtiquetaMuestraProductos("Unitario", 465,0,150,30); //unitario
		crearEtiquetaMuestraProductos("Importe", 615,0,150,30); //importe
		
		panel.add(panelMuestraProductos);
	}
	
	private void establecerEtiquetas() {
		JLabel codigoBarrasEtiq = new JLabel("Codigo de barras");
		codigoBarrasEtiq.setBounds(20,20,120,30);
		codigoBarrasEtiq.setOpaque(true);
		codigoBarrasEtiq.setBackground(new Color(62, 133, 36));
		codigoBarrasEtiq.setForeground(Color.white);
		
		JLabel ingresarCantidadEtiq = new JLabel("Cantidad");
		ingresarCantidadEtiq.setBounds(150,20,105,30);
		ingresarCantidadEtiq.setOpaque(true);
		ingresarCantidadEtiq.setBackground(new Color(62, 133, 36));
		ingresarCantidadEtiq.setForeground(Color.white);
		
		panel.add(codigoBarrasEtiq);
		panel.add(ingresarCantidadEtiq);
	}
	
	private void establecerCajasTexto() {
		codigoBarrasTexto = new JTextField();
		codigoBarrasTexto.setBounds(20, 50, 120, 25);
		codigoBarrasTexto.setBorder(null);
		panel.add(codigoBarrasTexto);
		
		ingresarCantidadTexto = new JTextField();
		ingresarCantidadTexto.setBounds(150,50,105,25);
		ingresarCantidadTexto.setBorder(null);
		ingresarCantidadTexto.setHorizontalAlignment(SwingConstants.RIGHT);
		panel.add(ingresarCantidadTexto);
	}
	
	private void establecerBotones() {
		JButton buscarArticuloBoton = new JButton("Buscar Artículo");
		buscarArticuloBoton.setBounds(280,44,155,32);
		
		URL linkLupa = getClass().getResource("/recursos/lupa.png");
	    if (linkLupa != null) {
	    	ImageIcon original = new ImageIcon(linkLupa);
	    	Image img = original.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
	        buscarArticuloBoton.setIcon(new ImageIcon(img));
	    }
	    
	    buscarArticuloBoton.addActionListener(e -> {
	        String codigo = codigoBarrasTexto.getText().trim();
	        String cantTexto = ingresarCantidadTexto.getText().trim();
	        
	        if (codigo.isEmpty() || cantTexto.isEmpty()) { //si el código no es encontrado
	            JOptionPane.showMessageDialog(this,
	                    "Ingrese un código de barras",
	                    "Error",
	                    JOptionPane.ERROR_MESSAGE);
	            return;
	        }
	        
	        int cantidad;
	        try {
	        	cantidad = Integer.parseInt(cantTexto);
	        	if(cantidad <= 0) throw new NumberFormatException();
	        }catch (NumberFormatException ex){
	        	JOptionPane.showMessageDialog(this,
	                    "Cantidad inválida",
	                    "Error",
	                    JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        Producto encontrado = buscarPorCodigoDeBarras(codigo);

	        if (encontrado != null) {
	            pago.agregarACompra(encontrado, cantidad);
	        	mostrarProductos();
	        	actualizarTotales();
	        } else {
	            JOptionPane.showMessageDialog(this,
	                    "Producto no encontrado",
	                    "Aviso",
	                    JOptionPane.WARNING_MESSAGE);
	        }
	    });
	    
		panel.add(buscarArticuloBoton);
	}
	
	private void botonesEspeciales() {
		JButton quitarProducto = new JButton();
		JButton descuentoProducto = new JButton();
		JButton recargoProducto = new JButton();
		
		JButton cambiarCantidadProducto = new JButton();
		JButton cambiarPrecioProducto = new JButton();
		
		JButton btnNuevaVenta = new JButton();
		JButton btnVerPrecio = new JButton();
		
		quitarProducto.setBounds(20,400,75,30);
		quitarProducto.setVisible(true);
		quitarProducto.setText("Quitar");
		panel.add(quitarProducto);
		
		quitarProducto.addActionListener(e -> {
			
			if (filaSeleccionada < 0) {
				JOptionPane.showMessageDialog(this,
						"Seleccione un producto",
						"Aviso",
						JOptionPane.WARNING_MESSAGE);
				return;
			}
			
			pago.getListaCompras().remove(filaSeleccionada);
			
			filaSeleccionada = -1;
			
			limpiarFilas();
			mostrarProductos();
			actualizarTotales();
		});
		
		descuentoProducto.setBounds(100,400,100,30);
		descuentoProducto.setVisible(true);
		descuentoProducto.setText("Descuento");
		panel.add(descuentoProducto);
		
		descuentoProducto.addActionListener(e -> {
			Float desc = pedirPorcentaje("Ingrese descuento:");
			if(desc != null) {
				pago.aplicarDescuento(desc);
				actualizarTotales();
			}
		});
		
		recargoProducto.setBounds(205,400,100,30);
		recargoProducto.setVisible(true);
		recargoProducto.setText("Recargo");
		panel.add(recargoProducto);
		
		recargoProducto.addActionListener(e -> {
		    Float rec = pedirPorcentaje("Ingrese recargo:");
		    if (rec != null) {
		        pago.aplicarRecargo(rec);
		        actualizarTotales();
		    }
		});

		
		cambiarCantidadProducto.setBounds(470,400,150,30);
		cambiarCantidadProducto.setVisible(true);
		cambiarCantidadProducto.setText("Cambiar cantidad");
		panel.add(cambiarCantidadProducto);
		
		cambiarCantidadProducto.addActionListener(e -> {

		    if (filaSeleccionada < 0) {
		        JOptionPane.showMessageDialog(this,
		                "Seleccione un producto",
		                "Aviso",
		                JOptionPane.WARNING_MESSAGE);
		        return;
		    }

		    ItemCompra item = pago.getListaCompras().get(filaSeleccionada);

		    String input = JOptionPane.showInputDialog(
		            this,
		            "Nueva cantidad:",
		            item.getCantidad()
		    );

		    if (input == null) return;

		    try {
		        int nuevaCantidad = Integer.parseInt(input);
		        if (nuevaCantidad <= 0) throw new NumberFormatException();

		        item.setCantidad(nuevaCantidad);

		        mostrarProductos();
		        actualizarTotales();

		    } catch (NumberFormatException ex) {
		        JOptionPane.showMessageDialog(this,
		                "Cantidad inválida",
		                "Error",
		                JOptionPane.ERROR_MESSAGE);
		    }
		});
		
		cambiarPrecioProducto.setBounds(630,400,140,30);
		cambiarPrecioProducto.setVisible(true);
		cambiarPrecioProducto.setText("Cambiar precio");
		panel.add(cambiarPrecioProducto);
		
		cambiarPrecioProducto.addActionListener(e -> {

		    if (filaSeleccionada < 0) {
		        JOptionPane.showMessageDialog(this,
		                "Seleccione un producto",
		                "Aviso",
		                JOptionPane.WARNING_MESSAGE);
		        return;
		    }

		    ItemCompra item = pago.getListaCompras().get(filaSeleccionada);

		    String input = JOptionPane.showInputDialog(
		            this,
		            "Nuevo precio:",
		            item.getPrecioUnitario()
		    );

		    if (input == null) return;

		    try {
		        float nuevoPrecio = Float.parseFloat(input);
		        if (nuevoPrecio <= 0) throw new NumberFormatException();

		        item.setPrecioUnitario(nuevoPrecio);

		        mostrarProductos();
		        actualizarTotales();

		    } catch (NumberFormatException ex) {
		        JOptionPane.showMessageDialog(this,
		                "Cantidad inválida",
		                "Error",
		                JOptionPane.ERROR_MESSAGE);
		    }
		});
		
		btnNuevaVenta.setBounds(790, 240, 140, 35);
		btnNuevaVenta.setVisible(true);
		LineBorder bordePersonalizado = new LineBorder(new Color(62, 133, 36), 2);
		btnNuevaVenta.setBorder(bordePersonalizado);
		btnNuevaVenta.setBackground(Color.WHITE);
		btnNuevaVenta.setForeground(new Color(62, 133, 36));
		btnNuevaVenta.setText("F4 - Nueva venta");
		panel.add(btnNuevaVenta);
		
		btnNuevaVenta.addActionListener(e -> {
			try {
				nuevaVenta();
			}catch (Exception nv) {
				System.out.println("No hay productos");
			}
		});
		
		btnVerPrecio.setBounds(940, 240, 150, 35);
		btnVerPrecio.setVisible(true);
		btnVerPrecio.setBorder(bordePersonalizado);
		btnVerPrecio.setBackground(Color.WHITE);
		btnVerPrecio.setForeground(new Color(62, 133, 36));
		btnVerPrecio.setText("F5 - Ver precio");
		panel.add(btnVerPrecio);
	}
	
	private void botonesPorSeccion() {
		JButton btnAlmacen = new JButton();
		JButton btnPanaderia = new JButton();
		JButton btnFiambreria = new JButton();
		JButton bntVerdurasFrutas = new JButton();
		JButton btnCarniceria = new JButton();
		JButton btnVarios = new JButton();
		
		btnAlmacen.setBounds(790, 290, 140, 30);
		btnAlmacen.setVisible(true);
		btnAlmacen.setText("Almacén");
		panel.add(btnAlmacen);
		
		btnPanaderia.setBounds(940, 290, 150, 30);
		btnPanaderia.setVisible(true);
		btnPanaderia.setText("Panadería");
		panel.add(btnPanaderia);
		
		btnFiambreria.setBounds(790, 330, 140, 30);
		btnFiambreria.setVisible(true);
		btnFiambreria.setText("Fiambrería");
		panel.add(btnFiambreria);
		
		bntVerdurasFrutas.setBounds(940, 330, 150, 30);
		bntVerdurasFrutas.setVisible(true);
		bntVerdurasFrutas.setText("Verduras y Frutas");
		panel.add(bntVerdurasFrutas);
		
		btnCarniceria.setBounds(790, 370, 140, 30);
		btnCarniceria.setVisible(true);
		btnCarniceria.setText("Carnicería");
		panel.add(btnCarniceria);
		
		btnVarios.setBounds(940, 370, 150, 30);
		btnVarios.setVisible(true);
		btnVarios.setText("Varios");
		panel.add(btnVarios);
	}
	
	private void crearPanelTotales() {
	    JPanel panelTotales = new JPanel();
	    panelTotales.setLayout(null);
	    panelTotales.setBounds(790, 30, 300, 200);
	    panelTotales.setBackground(Color.BLACK);
	    panelTotales.setBorder(javax.swing.BorderFactory.createLineBorder(Color.BLACK));

	    // SUBTOTAL
	    JLabel txtSubtotal = new JLabel("Subtotal");
	    txtSubtotal.setBounds(10, 10, 150, 25);
	    txtSubtotal.setForeground(new Color(62, 133, 36));

	    lblSubtotal = new JLabel("$ 0,00");
	    lblSubtotal.setBounds(170, 10, 120, 25);
	    lblSubtotal.setForeground(Color.GREEN);
	    lblSubtotal.setHorizontalAlignment(SwingConstants.RIGHT);

	    // DESCUENTO
	    JLabel txtDescuento = new JLabel("Descuento/Recargo");
	    txtDescuento.setBounds(10, 45, 150, 25);
	    txtDescuento.setForeground(Color.WHITE);

	    lblDescuento = new JLabel("$ 0,00");
	    lblDescuento.setBounds(170, 45, 120, 25);
	    lblDescuento.setForeground(Color.GREEN);
	    lblDescuento.setHorizontalAlignment(SwingConstants.RIGHT);

	    // TOTAL (destacado)
	    JLabel txtTotal = new JLabel("Total");
	    txtTotal.setBounds(10, 90, 150, 30);
	    txtTotal.setForeground(new Color(62, 133, 36));

	    lblTotal = new JLabel("$ 0,00");
	    lblTotal.setBounds(130, 90, 160, 30);
	    lblTotal.setForeground(Color.GREEN);
	    lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);

	    // BOTÓN COBRAR
	    JButton btnCobrar = new JButton("F2 - Cobrar");
	    btnCobrar.setBounds(10, 140, 280, 50);
	    btnCobrar.setBackground(new Color(80, 160, 40));
	    btnCobrar.setForeground(Color.WHITE);
	    btnCobrar.setFocusPainted(false);
	    
	    btnCobrar.addActionListener(e-> {
	    	
	    	if (pago == null) {
	            JOptionPane.showMessageDialog(
	                    this,
	                    "No hay productos.",
	                    "Error",
	                    JOptionPane.ERROR_MESSAGE
	            );
	            return;
	        }
	    	
	    	float total = pago.calcularTotal();
	    	JOptionPane.showMessageDialog(this, "Total a pagar: $" + total,"Cobro",JOptionPane.INFORMATION_MESSAGE);
	    	pago.crearRecibo();
	    });

	    panelTotales.add(txtSubtotal);
	    panelTotales.add(lblSubtotal);
	    panelTotales.add(txtDescuento);
	    panelTotales.add(lblDescuento);
	    panelTotales.add(txtTotal);
	    panelTotales.add(lblTotal);
	    panelTotales.add(btnCobrar);

	    panel.add(panelTotales);
	}

	private void actualizarTotales() {
	    float subtotal = pago.getSubtotal();
	    float ajuste = pago.getAjuste(); // luego lo podés cambiar
	    float total = pago.calcularTotal();

	    lblSubtotal.setText(String.format("$ %.2f", subtotal));
	    lblDescuento.setText(String.format("$ %.2f", ajuste));
	    lblTotal.setText(String.format("$ %.2f", total));
	}

	private List<Producto> catalogo = List.of(
			new Producto("2737213237","ROCKLETS CHOCOLATE 120 GRS",5290),
			new Producto("7123213812","MANTECOL 253 GRS",5500),
			new Producto("8127831823","PAN DULCE BETULAR PATISSERIE",56000),
			new Producto("1927718214","SIDRA DEL VALLE 720 ML",3700),
			new Producto("4721812312","PAN DULCE DON SATUR SIN FRUTAS",2719.6f)
		);

	private Producto buscarPorCodigoDeBarras(String codigo) {
		for(Producto p: catalogo) {
			if(p.getCodigo().equals(codigo)) 
				return p;			
		}
		return null;
	}
	
	private void resaltarFilaSeleccionada() {
	    int indexPanel = 0;

	    for (Component c : panelMuestraProductos.getComponents()) {
	        if (c instanceof JPanel) {
	            if (indexPanel == filaSeleccionada) { 
	                c.setBackground(new Color(200, 230, 200));
	            } else {
	               c.setBackground(Color.WHITE);
	            }
	            indexPanel++;
	        }
	    }
	}

	private void limpiarFilas() {
	    Component[] comps = panelMuestraProductos.getComponents();
	    for (Component c : comps) {
	        if (c instanceof JPanel) {
	            panelMuestraProductos.remove(c);
	        }
	    }
	    filaActual = 0;
	}

	private void agregarFilaProducto(ItemCompra item) {
	    int y = Y_INICIAL + filaActual * ALTO_FILA;
	    int indiceFila = filaActual;
	    
	    Producto p = item.getProducto();
	    JPanel fila = new JPanel(null);
	    fila.setBounds(0,y,750,ALTO_FILA);
	    fila.setBackground(Color.WHITE);
	    
	    JLabel lblID = new JLabel(String.valueOf(filaActual+1));
	    JLabel lblCodigo = new JLabel(p.getCodigo());
	    JLabel lblCantidad = new JLabel(String.valueOf(item.getCantidad()));
	    JLabel lblUnitario = new JLabel(String.valueOf(item.getPrecioUnitario()));
	    JLabel lblImporte = new JLabel(String.valueOf(item.getSubtotal()));
	    JLabel lblDescripcion = new JLabel(p.getDescripcion());
	    
	    lblID.setBounds(20,0,20,ALTO_FILA);
	    lblCodigo.setBounds(60, 0, 180, ALTO_FILA);
	    lblDescripcion.setBounds(180, 0, 200, ALTO_FILA);
	    lblDescripcion.setHorizontalAlignment(SwingConstants.LEFT);

	    lblCantidad.setBounds(440, 0, 100, ALTO_FILA);
	    lblUnitario.setBounds(580, 0, 100, ALTO_FILA);
	    lblImporte.setBounds(650, 0, 100, ALTO_FILA);
	    
	    fila.add(lblID);
	    fila.add(lblCodigo);
	    fila.add(lblCantidad);
	    fila.add(lblImporte);
	    fila.add(lblDescripcion);
	    fila.add(lblUnitario);
	    
	    fila.addMouseListener(new java.awt.event.MouseAdapter() {
	        @Override
	        public void mouseClicked(java.awt.event.MouseEvent e) {
	            filaSeleccionada = indiceFila;
	            resaltarFilaSeleccionada();
	        }
	    });
	    
	    panelMuestraProductos.add(fila);
	    filaActual++;

	    panelMuestraProductos.revalidate();
	    panelMuestraProductos.repaint();
	}

	private void mostrarProductos() {
	    limpiarFilas();

	    for (ItemCompra item: pago.getListaCompras()) {
	    	agregarFilaProducto(item);
	    }
	    
	    panelMuestraProductos.revalidate();
	    panelMuestraProductos.repaint();
	}
	
	private void nuevaVenta() {
		pago.limpiarCompra();
		
		filaSeleccionada = -1;
		filaActual = 0;
		
		limpiarFilas();
		panelMuestraProductos.repaint();
		
		lblSubtotal.setText("$ 0,00");
		lblDescuento.setText("$ 0,00");
		lblTotal.setText("$ 0,00");

		// 5. Limpiar campos de texto
		codigoBarrasTexto.setText("");
		ingresarCantidadTexto.setText("");

		// 6. Foco listo para la próxima venta
		codigoBarrasTexto.requestFocus();
	}
	
	private Float pedirPorcentaje(String mensaje) {
	    String input = JOptionPane.showInputDialog(this, mensaje);
	    if (input == null) return null;

	    try {
	        float valor = Float.parseFloat(input);
	        if (valor <= 0 || valor > 100)
	            throw new IllegalArgumentException();
	        return valor;
	    } catch (Exception e) {
	        JOptionPane.showMessageDialog(this,
	                "Valor inválido (1 a 100)",
	                "Error",
	                JOptionPane.ERROR_MESSAGE);
	        return null;
	    }
	}
	
	private void crearFooter() {
	    JPanel footer = new JPanel();
	    footer.setLayout(null);
	    footer.setBackground(new Color(62, 133, 36));

	    int altoVentana = this.getHeight();

	    footer.setBounds(0, altoVentana - 75, getWidth(), 55);
	    
	    JLabel lblCaja = new JLabel("Caja:");
	    lblCaja.setForeground(Color.LIGHT_GRAY);
	    lblCaja.setBounds(20, 12, 50, 20);

	    JComboBox<String> comboCaja = new JComboBox<>();
	    comboCaja.addItem("01");
	    comboCaja.addItem("02");
	    comboCaja.addItem("03");

	    comboCaja.setBounds(70, 12, 70, 25);

	    // acción al cambiar selección
	    comboCaja.addActionListener(e -> {
	        String cajaSeleccionada = (String) comboCaja.getSelectedItem();
	        nuevaVenta();
	    });
	    
	    JLabel lblCajero = new JLabel("Cajero:");
	    lblCajero.setForeground(Color.LIGHT_GRAY);
	    lblCajero.setBounds(150, 12, 50, 20);

	    SistemaCaja sistema = new SistemaCaja();
	    sistema.agregarCajero(new Cajero("Juan"));
	    sistema.agregarCajero(new Cajero("María"));

	    JComboBox<Cajero> comboCajero = new JComboBox<>();

	    for (Cajero c : sistema.getCajeros()) {
	    	comboCajero.addItem(c);
	    }
	    
	    comboCajero.setBounds(210, 12, 90, 25);

	    comboCajero.addActionListener(e -> {
	    	Cajero cajeroSeleccionado = (Cajero) comboCajero.getSelectedItem();
	        nuevaVenta();
	    });
	    
	    footer.add(lblCaja);
	    footer.add(comboCaja);
	    footer.add(lblCajero);
	    footer.add(comboCajero);

	    panel.add(footer);
	}

}
