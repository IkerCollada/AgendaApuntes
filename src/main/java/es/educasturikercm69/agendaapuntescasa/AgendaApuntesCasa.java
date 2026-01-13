/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package es.educasturikercm69.agendaapuntescasa;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Iker
 */
public class AgendaApuntesCasa {
    private static Scanner sc = new Scanner (System.in);
    private static ArrayList <Contacto> contactos = new ArrayList();
    public static void main(String[] args) {
        
    }
    
    public static void cargaDatos() {
        contactos.add(new Contacto("Ana", "666666000", "ana@hotmail.com ", LocalDate.parse("2000-12-18")));
        contactos.add(new Contacto("Pepe", "666666111", "pepe@hotmail.com", LocalDate.parse("2001-12-18")));
        contactos.add(new Contacto("Eva", "666666222", "eva@hotmail.com ", LocalDate.parse("2002-12-18")));
        contactos.add(new Contacto("Julia", "666666333", "julia@hotmail.com", LocalDate.parse("2000-11-27")));
        contactos.add(new Contacto("Luis", "666666444", "luis@hotmail.com", LocalDate.parse("2004-04-04")));
        contactos.add(new Contacto("Bea", "666666555", "bea@hotmail.com ", LocalDate.parse("2005-12-18")));
        contactos.add(new Contacto("Lucas", "666666666", "lucas@hotmail.com", LocalDate.parse("2006-12-18")));
        contactos.add(new Contacto("Olivia", "666666777", "olivia@hotmail.com", LocalDate.parse("2007-02-28")));
        contactos.add(new Contacto("Tomas", "666666888", "tomas@hotmail.com", LocalDate.parse("2008-12-02")));
        contactos.add(new Contacto("Marta", "666666999", "marta@hotmail.com", LocalDate.parse("2009-11-27")));
    }
    
    //prueba de sincronización
    
    
    
}
