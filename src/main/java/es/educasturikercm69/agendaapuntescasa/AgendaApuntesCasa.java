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
        //menu();
        cargaDatos();
       //ejercicio2();
       //ejercicio3();
       //ejercicio4();
       ejercicio5();
    }
    
    public static void menu(){
        int opcion;
        do {   
            System.out.println("\t\t\t\n\nMENÚ AGENDA");
            System.out.println("\t\t\1- Lista de contactos");
            System.out.println("\t\t\2- Añadir contacto");
            System.out.println("\t\t\3- Modificar contacto");
            System.out.println("\t\t\4- Eliminar contacto");
            System.out.println("\t\t\5- Grupos ");
            opcion = sc.nextInt();
            
            switch (opcion) {
                case 1:
                    listaContactos();
                    break;
                case 2:
                    añadirContacto();
                    break;
                case 3:
                    eliminarContacto();
                    break;
                case 4:
                    System.out.println("");
                    break;
            }
        } while (opcion != 9);
    }
    
    public static void listaContactos(){
        for (Contacto c : contactos) {
            System.out.println(c);
        }
    }
    
    public static void añadirContacto(){
        System.out.print("Nombre: ");
        String nombre = sc.next();
        System.out.print("Número: ");
        String telefono = sc.next();
        System.out.print("Email: ");
        String email = sc.next();
        System.out.print("Fecha de nacimiento: ");
        String fechaNac = sc.next();
        System.out.print("Grupo: ");
        String grupo = sc.next();
        
        contactos.add(new Contacto(nombre, telefono, email, LocalDate.parse(fechaNac), grupo));
        System.out.println("Contacto añadido. Consulte la lista de contactos.");
    }
    
    public static void modificarContacto(){
        System.out.print("Número del contacto: ");
        String numero = sc.next();
        
        int p = buscaContacto(numero);
        
        if (p == -1) {
            System.out.println("No se encuentra ningún contacto en el ArrayList.");
        } else {
            System.out.println("El contacto es: " + contactos.get(p));
        System.out.print("Nombre: ");
        String nombre = sc.next();
        System.out.print("Número: ");
        numero = sc.next();
        System.out.print("Email: ");
        String email = sc.next();
        System.out.print("Fecha de nacimiento: ");
        String fechaNac = sc.next();
        System.out.print("Grupo: ");
        String grupo = sc.next();
        
        contactos.get(p).setNombre(nombre);
        contactos.get(p).setNumero(numero);
        contactos.get(p).setEmail(email);
        contactos.get(p).setFechaNac(LocalDate.parse(fechaNac));
        contactos.get(p).setGrupo(grupo);
        System.out.println("Consulte la lista de contactos.");
        }
    }
    
    public static void eliminarContacto(){
        System.out.print("Número del contacto a eliminar: ");
        String numero = sc.next();
        
        int p = buscaContacto(numero);
        
        if (p == -1) {
           System.out.println("No se encuentra ningún contacto en el ArrayList.");
        } else {
            System.out.println("El contacto es: " + contactos.get(p));
            contactos.remove(p);
            System.out.println("Consulte la lista de contactos.");
        }
    }
    
    
    //<editor-fold defaultstate="collapsed" desc="EJERCICIOS DEL EXAMEN">
/*El primer ejercicio pide añadir un nuevo string a la clase "Contacto" que se llame "Grupo". Al hacerlo,
    que todo vaya en orden y no dé problemas el programa.*/
    public static void ejercicio2(){
        //Se hace un listado de contactos que muestre por pantalla un grupo que yo teclee.
        System.out.print("Grupo de contactos a listar: ");
        String grupo = sc.next();
        
        for (Contacto c : contactos) {
            if (c.getGrupo().equalsIgnoreCase(grupo)) {
                System.out.println(c);
            }
        }
        //TRANSFORMADO EN PROGRAMACIÓN FUNCIONAL (CÓDIGO DE UNA SOLA LÍNEA):
        System.out.println("\n\n\nGrupo de contactos a listar, pero esta vez en programación funcional:");
        contactos.stream().filter(c->c.getGrupo().equalsIgnoreCase(grupo)).forEach(c->System.out.println(c));
    }
    
    public static void ejercicio3(){
        LocalDate hoy = LocalDate.now();
        for (Contacto c : contactos) {
            if (hoy.getDayOfMonth() == c.getFechaNac().getDayOfMonth() && 
                    hoy.getDayOfYear() == c.getFechaNac().getDayOfYear()) {
                System.out.println(c.getNombre() + " cumple años hoy.");
            }
        }
    //PASADO A PROGRAMACIÓN FUNCIONAL:
        System.out.println("\n\nCumpleaños, pero esta vez en programación funcional");
        contactos.stream().filter(c->c.getFechaNac().getMonthValue() == hoy.getMonthValue() &&
                c.getFechaNac().getDayOfYear() == hoy.getDayOfYear()).forEach(c-> System.out.println(c.getNombre() + " cumple años hoy."));
    }
    
    public static void ejercicio4(){
        //Se muestra por pantalla el total de grupos.
        int totalFam = 0;
        int totalEst = 0;
        int totalOcio = 0;
        int totalDeporte = 0;
        int totalInter = 0;
        for (Contacto c : contactos) {
            if (c.getGrupo().equalsIgnoreCase("Familia")) {
                totalFam++;
            }
            
            if (c.getGrupo().equalsIgnoreCase("Estudios")) {
                totalEst++;
            }
            
            if (c.getGrupo().equalsIgnoreCase("Ocio")) {
                totalOcio++;
            }
            
            if (c.getGrupo().equalsIgnoreCase("Deporte")) {
                totalDeporte++;
            }
            
            if (c.getGrupo().equalsIgnoreCase("Internet")) {
                totalInter++;
            }
        }
        System.out.println("Familia: " + totalFam);
        System.out.println("Estudios: " + totalEst);
        System.out.println("Ocio: " + totalOcio);
        System.out.println("Deporte: " + totalDeporte);
        System.out.println("Internet: " + totalInter);
    }
    
     public static void ejercicio5(){
         //Se solicita un grupo por teclado y ese grupo queda totalmente eliminado
         System.out.println("Solicite un grupo para eliminar: ");
         String grupo = sc.next();
         int pos = 0;
         for (Contacto c : contactos) {
             if (c.getGrupo().equalsIgnoreCase(grupo)) {
                 contactos.remove(pos);
             }
             pos++;
         }
         System.out.println("Contactos del grupo " + grupo + "eliminados. Comprobando el listado...");
         contactos.stream().forEach(c->System.out.println(c));
     } //este ejercicio da problemas. Hay que corregirlo.
//</editor-fold>
    public static int buscaContacto(String numero){
        int p = -1;
        int pos = 0;
        for (Contacto c: contactos) {
            if (c.getNumero().equalsIgnoreCase(numero)) {
                p = pos;
                break;
            }
        }
        return p;
    }
    public static void cargaDatos() {
        contactos.add(new Contacto("Ana", "666666000", "ana@hotmail.com ", LocalDate.parse("2000-01-15"), "Familia"));
        contactos.add(new Contacto("Pepe", "666666111", "pepe@hotmail.com", LocalDate.parse("2001-01-15"), "Familia"));
        contactos.add(new Contacto("Eva", "666666222", "eva@hotmail.com ", LocalDate.parse("2002-01-15"), "Familia"));
        contactos.add(new Contacto("Julia", "666666333", "julia@hotmail.com", LocalDate.parse("2000-11-27"), "Estudios"));
        contactos.add(new Contacto("Luis", "666666444", "luis@hotmail.com", LocalDate.parse("2004-04-04"), "Estudios"));
        contactos.add(new Contacto("Bea", "666666555", "bea@hotmail.com ", LocalDate.parse("2005-12-18"), "Ocio"));
        contactos.add(new Contacto("Lucas", "666666666", "lucas@hotmail.com", LocalDate.parse("2006-12-18"), "Ocio"));
        contactos.add(new Contacto("Olivia", "666666777", "olivia@hotmail.com", LocalDate.parse("2007-02-28"), "Deporte"));
        contactos.add(new Contacto("Tomas", "666666888", "tomas@hotmail.com", LocalDate.parse("2008-12-02"), "Deporte"));
        contactos.add(new Contacto("Marta", "666666999", "marta@hotmail.com", LocalDate.parse("2009-11-27"), "Internet"));
    }
}
