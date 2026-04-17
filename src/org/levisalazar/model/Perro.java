
package org.levisalazar.model;

/**
 *
 * @author Levi Salazar Muñoz 
 */
public class Perro extends animal {
    //atributos de clase: nombre y color 
    private boolean trucos; 
    
    
    //constructor 
    public Perro(){}
    
    @Override 
    public void hablar(){
           System.out.println("Guau,guau");
    }
    
}

   
