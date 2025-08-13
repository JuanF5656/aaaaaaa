import persona.Direccion;
import persona.Persona;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Persona juanita = new Persona(1L, "Juanita", "López", "juanitaaa@gmail.com");
        Direccion d = new Direccion("calle 10", "Medellín", "Ant", "54011", "Colombia");

        juanita.agregaDireccion(d);

        juanita.verDirecciones();

        d.setCiudad("Envighetto");

        juanita.verDirecciones();

        System.out.println(juanita.getNombre()+"\nid: "+juanita.getId()+"\n"+d.getCalle());
    }
}


