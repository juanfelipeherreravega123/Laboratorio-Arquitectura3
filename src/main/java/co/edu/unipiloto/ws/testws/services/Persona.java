package co.edu.unipiloto.ws.testws.services;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "persona")
@XmlType(propOrder = {"id", "nombre", "edad", "salario"})
public class Persona {

    private static final double SALARIO_MINIMO = 1300000;

    private int id;
    private String nombre;
    private int edad;
    private double salario;

    public Persona() {
    }

    public Persona(int id, String nombre, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        calcularSalario();
    }

    private void calcularSalario() {
        this.salario = (this.edad * SALARIO_MINIMO) / 3.0;
    }

    @XmlElement
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @XmlElement
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @XmlElement
    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
        calcularSalario();
    }

    @XmlElement
    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
