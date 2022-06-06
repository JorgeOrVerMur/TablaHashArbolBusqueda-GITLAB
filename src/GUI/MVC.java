/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

import GUI.Vista;
import ufps.util.colecciones_seed.TablaHash_AB;
import ufps.vistas.TestTablaHash_AB;

/**
 *
 * @author Jorge Orlando Vera
 */
public class MVC {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        TestTablaHash_AB mod = new TestTablaHash_AB();
        Vista view = new Vista();
        
        Controlador ctrl = new Controlador(view, mod);
        ctrl.iniciar();
        view.setVisible(true);
    }
    
}