package modelo;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Entity
public class Cliente implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nombre;
    private String apellido1;
    private String apellido2;
    private String comercialPrincipal;
    private Long idEmpresa;

  
    @ElementCollection
    private List<LocalDate> visitasRealizadas;


    public Cliente() {
        this.visitasRealizadas = new ArrayList<>();
    }

    public Cliente(String nombre, String apellido1, String apellido2,
                   String comercialPrincipal, Long idEmpresa) {
        this.nombre            = nombre;
        this.apellido1         = apellido1;
        this.apellido2         = apellido2;
        this.comercialPrincipal = comercialPrincipal;
        this.idEmpresa         = idEmpresa;
        this.visitasRealizadas = new ArrayList<>();
    }

  
    public Long getId()                          { return id; }
    public void setId(Long id)                   { this.id = id; }

    public String getNombre()                    { return nombre; }
    public void setNombre(String nombre)         { this.nombre = nombre; }

    public String getApellido1()                 { return apellido1; }
    public void setApellido1(String apellido1)   { this.apellido1 = apellido1; }

    public String getApellido2()                 { return apellido2; }
    public void setApellido2(String apellido2)   { this.apellido2 = apellido2; }

    public String getComercialPrincipal()                        { return comercialPrincipal; }
    public void setComercialPrincipal(String comercialPrincipal) { this.comercialPrincipal = comercialPrincipal; }

    public Long getIdEmpresa()                   { return idEmpresa; }
    public void setIdEmpresa(Long idEmpresa)     { this.idEmpresa = idEmpresa; }

    public List<LocalDate> getVisitasRealizadas()                          { return visitasRealizadas; }
    public void setVisitasRealizadas(List<LocalDate> visitasRealizadas)    { this.visitasRealizadas = visitasRealizadas; }

    public void addVisita(LocalDate fecha) {
        if (this.visitasRealizadas == null) {
            this.visitasRealizadas = new ArrayList<>();
        }
        this.visitasRealizadas.add(fecha);
    }


    @Override
    public String toString() {
        return "Cliente{"          +
               "id="               + id               +
               ", nombre='"        + nombre           + '\'' +
               ", apellido1='"     + apellido1        + '\'' +
               ", apellido2='"     + apellido2        + '\'' +
               ", comercial='"     + comercialPrincipal + '\'' +
               ", idEmpresa="      + idEmpresa        +
               ", visitas="        + visitasRealizadas +
               '}';
    }
}