
package com.umg.api.model;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;
@JsonIgnoreProperties(ignoreUnknown = true)
/**
 *
 * @author JOSUE RAMOS
 */
public class Customer {
    private int id;
    private String titulo;
    private String descripcion;
    private String artista;
    private int duracion;
    private String extencion;
    private String albun;
    private String  fecha_lanzamiento;

    public Customer() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getExtencion() {
        return extencion;
    }

    public void setExtencion(String extencion) {
        this.extencion = extencion;
    }

    public String getAlbun() {
        return albun;
    }

    public void setAlbun(String albun) {
        this.albun = albun;
    }

public String getFecha_lanzamiento() {
    return fecha_lanzamiento;
}

public void setFecha_lanzamiento(String fecha_lanzamiento) {
    this.fecha_lanzamiento = fecha_lanzamiento;
}
    
    
}
