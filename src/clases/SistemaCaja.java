package clases;

import java.util.ArrayList;
import java.util.List;

public class SistemaCaja {
    private List<Cajero> cajeros = new ArrayList<>();

    public void agregarCajero(Cajero c) {
        cajeros.add(c);
    }

    public List<Cajero> getCajeros() {
        return cajeros;
    }
}
