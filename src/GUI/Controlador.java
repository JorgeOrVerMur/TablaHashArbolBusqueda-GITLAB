/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import ufps.util.colecciones_seed.TablaHash_AB;
import ufps.vistas.TestTablaHash_AB;

/**
 *
 * @author Jorge Orlando Vera
 */
public class Controlador implements ActionListener {

    private Vista view;
    private TestTablaHash_AB model;

    public Controlador(Vista view, TestTablaHash_AB model) {
        this.view = view;
        this.model = model;
        this.view.btnAceptar.addActionListener(this);
        //this.view.btnMultiplicar.addActionListener(this);
        
    }
    
    public void iniciar()
    {
        view.setTitle("MVC Multiplicar");
        view.setLocationRelativeTo(null);
    }
  
    public void actionPerformed(ActionEvent e)
    {
//        model.setNumerUno(Integer.parseInt(view.txtNumeroUno.getText()));
//        model.setNumeroDos(Integer.parseInt(view.txtNumeroDos.getText()));
//        model.multiplicar();
                
        model.crear_TablaHashAB2(Integer.parseInt(view.txtTamanio.getText()));
        
        //view.txtResultado.setText(String.valueOf(model.getResultado()));
    }
    
}