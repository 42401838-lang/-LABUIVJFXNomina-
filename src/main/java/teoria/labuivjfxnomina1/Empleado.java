/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teoria.labuivjfxnomina1;

public class Empleado {

    private String nombre;
    private String apellidos;
    private String puesto;
    private double horasTrabajadas;
    private double pagoXHoras;
    private  String matricula;

    public Empleado(String matricula, String nombre, String apellidos, String puesto, double horasTrabajadas, double pagoXHoras) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.puesto = puesto;
        this.horasTrabajadas = horasTrabajadas;
        this.pagoXHoras = pagoXHoras;
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

   
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(double horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getPagoXHoras() {
        return pagoXHoras;
    }

    public void setPagoXHoras(double pagoXHoras) {
        this.pagoXHoras = pagoXHoras;
    }

    public double getSalarioNeto() {
        return calcularSalarioNeto();
    }

    private double calcularSalarioNeto() {
        double horasExtras = 0.0;
        double pagoPorHorasExtras = 0.0;
        if (horasTrabajadas > 40) {
            horasExtras = horasTrabajadas - 40;
            pagoPorHorasExtras = pagoXHoras * 1.10;
        }
        return horasTrabajadas * pagoXHoras + horasExtras * pagoPorHorasExtras;
    }
}
