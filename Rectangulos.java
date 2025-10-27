/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package costructoress;

/**
 *
 * @author labesp
 */
public class Rectangulos {
    
        private int altura; 
        private int ancho; 
        public Rectangulos(int altura , int ancho){
            this.ancho = ancho; 
            this.altura = altura;      
            
        }
        public Rectangulos(int lado){
            this.ancho=lado; 
            this.altura=lado; 
        }    
        public int getAncho(){
            return ancho; 
        }
        public int getAltura(){
            return altura; 
        }
}
