/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package costructoress;

/**
 *
 * @author labesp 
 */
public class Costructoress {  

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       Empleado exp = new Empleado("Jose Luis"); 
       System.out.println(exp.getNombre());
       //rectangulo sobcrg
       Rectangulos rec = new Rectangulos(10,20); 
       System.out.println(rec.getAncho() * rec.getAltura());
       Rectangulos sqr = new Rectangulos(10); 
       System.out.println(sqr.getAncho()*sqr.getAltura());
       //encdnmto
       //vehiculo
       Vehiculo auto = new Vehiculo();
       System.out.println(auto.getMarca()); 
       Vehiculo auto1 = new Vehiculo("Marca"); 
       System.out.println(auto1.getMarca()); 
       //studiantes 
       Estudiante estu1 = new Estudiante("juanito");
       Estudiante estu2 = new Estudiante(estu1); 
       System.out.println(estu1.getNombre());
        System.out.println(estu2.getNombre());
    }
    
}
