/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.educasturikercm69.agendaapuntescasa;

import java.time.LocalDate;

/**
 *
 * @author Iker
 */
public class Contacto {
    private String nombre;
    private String numero;
    private String email;
    private LocalDate fechaNac;

    public Contacto(String nombre, String numero, String email, LocalDate fechaNac) {
        this.nombre = nombre;
        this.numero = numero;
        this.email = email;
        this.fechaNac = fechaNac;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
    }

    @Override
    public String toString() {
        return nombre + " - " + numero + " - " + email + " - " + fechaNac;
    }
}
