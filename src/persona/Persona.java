package persona;

import java.util.ArrayList;

public class Persona {
    private long id;
    private String nombre;
    private String apellido;
    private String email;

    private ArrayList<Direccion> direcciones;
    private ArrayList<CuentaBancaria> cuentas;

    public Persona() {}

    public Persona(long id, String nombre, String apellido, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.direcciones = new ArrayList<>();
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }





    public void agregaDireccion(Direccion d) {
        this.direcciones.add(d);
    }
    public void verDirecciones() {
        for (int i = 0; i < this.direcciones.size(); i++) {
            System.out.println(this.direcciones.get(i).toString());
        }
    }

    public void agregarCuenta(CuentaBancaria c){
        this.cuentas.add(c);
    }
    public void verCuentas(){
        for(CuentaBancaria c:this.cuentas){
            System.out.println(c);
        }
    }

    public void retirarDinero(long idCuenta, long saldo){
        for(int i=0;i<this.cuentas.size();i++){
            if(this.cuentas.get(i).getNumero()==idCuenta){
                this.cuentas.get(i).retiro(saldo);
                return;
            }
        }
        System.out.println("Cuenta no encontrada");
    }
}
