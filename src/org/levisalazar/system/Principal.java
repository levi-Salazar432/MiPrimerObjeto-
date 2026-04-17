
package org.levisalazar.system;

import org.levisalazar.model.Perro; 

import org.levisalazar.model.gato;
/**
 *
 * @author informatica
 */
public class Principal {
    public static void main(String[] args) {
        System.out.println("Hola mundo es mi primer objeto(aun no esta)");
        //instancia de clase perro: new   
        
        Perro scooby = new Perro();
        //scooby.nombre = "PATRICIO";
        System.out.println("Nombre: "+ scooby.getNombre()+".");
        scooby.setNombre("scooby");
        System.out.println("Nombre despues del set : "+ scooby.getNombre());
        
        System.out.println("color: " + scooby.getColor()+ ".");
        scooby.setColor("Naranja");
        System.out.println("Color despues del set: "+ scooby.getColor());
        
        gato tommy = new gato();
        System.out.println("Nombre: "+ tommy.getNombre()+ ".");
        tommy.setNombre("Tommy");
        System.out.println("Nombre despues del set : "+ tommy.getNombre());
        
        System.out.println("Color: " + tommy.getColor() + ". ");
        tommy.setColor("Negro");
        System.out.println("Color despues del set: " + tommy.getColor());

        //scooby.ladrar();
        //tommy.maullar();
        System.out.println("Estan vivooooo ooooooooooooooooo");
    }
    
}
    

    
        

    

