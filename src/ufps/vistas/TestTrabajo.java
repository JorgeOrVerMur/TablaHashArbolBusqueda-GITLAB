/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ufps.vistas;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jorge Orlando Vera
 */
public class TestTrabajo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<String> nombres = new ArrayList();
        nombres.add("abcde");
        nombres.add("edcba");
        nombres.add("pedro");
        
        for(int i=0 ; i<= nombres.size(); i++){
            System.out.println("HASH de: "+nombres.get(i) +" es : "+nombres.get(i).hashCode());
            
        }
    }
}
