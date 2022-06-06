/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ufps.vistas;

import java.util.Scanner;
import javax.swing.JOptionPane;
import ufps.util.colecciones_seed.ArbolBinarioBusqueda;
import ufps.util.colecciones_seed.TablaHash_AB;
import ufps.util.varios.graficador.BTreePrinter;
import static ufps.vistas.Test_Algunas_Estructuras.crear_TablaHashAB;

/**
 *
 * @author Jorge Orlando Vera
 */
public class TestTablaHash_AB {
    public static void main(String args[])
    {
        System.out.println("TABLA HASH CON ARBOL BINARIO DE BUSQUEDA");
        //crear_TablaHashAB();
        //crear_TablaHashAB2();
    
    }

        public static void crear_TablaHashAB2(int x) {
//            int clave1 = 4263;
//            int clave2 = 3043;
//            int clave3 = 5414;
//            int clave4 = 3744;
//            int clave5 = 9472;
//            int clave6 = 5827;
//            int clave7 = 8725;
//            int clave8 = 0;
            

            ArbolBinarioBusqueda<String> arbol = new ArbolBinarioBusqueda();
            TablaHash_AB tabla = new TablaHash_AB();
            Scanner lectura = new Scanner (System.in);   
            //String s = JOptionPane.showInputDialog("Cuantos datos desea agregar : ");
            //int ss = Integer. parseInt(s);
            int ss = x;
            
            
        for(int i=0;i<ss;i++)
        {
            
            String nombre = JOptionPane.showInputDialog("Nombre que desea agregar : ");
            String codigo = JOptionPane.showInputDialog("Codigo que desea agregar a "+nombre);
            int codigoo = Integer. parseInt(codigo);
            
            arbol.insertar(nombre);
            tabla.insertar(codigoo, nombre);
                        
        }                  
            
//            arbol.insertar("uno");
//            arbol.insertar("dos");
//            arbol.insertar("tres");
//            arbol.insertar("cuatro");
//            arbol.insertar("cinco");
//            arbol.insertar("seis");
//            arbol.insertar("siete");
//
//
//
//
//            tabla.insertar(clave1, "uno");
//            tabla.insertar(clave2, "dos");
//            tabla.insertar(clave3, "tres");
//            tabla.insertar(clave4, "cuatro");
//            tabla.insertar(clave5, "cinco");
//            tabla.insertar(clave6, "seis");
//            tabla.insertar(clave7, "siete");
            
            

            System.out.println(""+tabla.imprimir());
            
            String s1 = JOptionPane.showInputDialog("Dato que desea eliminar : ");
            int ss1 = Integer. parseInt(s1);
            
            System.out.println("borra clave: "+tabla.getObjeto(ss1));
            tabla.eliminar(ss1);
            
            System.out.println(""+tabla.imprimir());

            String s2 = JOptionPane.showInputDialog("Dato que desea buscar : ");
            int ss2 = Integer. parseInt(s2);
            System.out.println("obtiene clave 2 " + tabla.getObjeto(ss2).toString());
        }
        

    public static void crear_TablaHashAB() {
            int clave1 = 4263;
            int clave2 = 3043;
            int clave3 = 5414;
            int clave4 = 3744;
            int clave5 = 9472;
            int clave6 = 5827;
            int clave7 = 8725;
            

            ArbolBinarioBusqueda<String> arbol = new ArbolBinarioBusqueda();

            arbol.insertar("uno");
            arbol.insertar("dos");
            arbol.insertar("tres");
            arbol.insertar("cuatro");
            arbol.insertar("cinco");
            arbol.insertar("seis");
            arbol.insertar("siete");


            TablaHash_AB tabla = new TablaHash_AB();

            tabla.insertar(clave1, "uno");
            tabla.insertar(clave2, "dos");
            tabla.insertar(clave3, "tres");
            tabla.insertar(clave4, "cuatro");
            tabla.insertar(clave5, "cinco");
            tabla.insertar(clave6, "seis");
            tabla.insertar(clave7, "siete");
            
            

            System.out.println(""+tabla.imprimir());
            
            System.out.println("borra clave: "+tabla.getObjeto(clave4));
            tabla.eliminar(clave4);
            System.out.println(""+tabla.imprimir());

            System.out.println("obtiene clave 2: " + tabla.getObjeto(clave2).toString());
            
            
            
//            System.out.println("\n");
//            System.out.println("IMPRIMIR ");
//            
//            arbol.setRaiz(raiz);
//            BTreePrinter.printNode(arbol.getRaiz());
            


//            int number1 = clave2;
//            System.out.println("clave2: "+clave2);
//
//            String number = String.valueOf(number1);
//
//            char[] digits1 = number.toCharArray();
//
//                    int codigoASCII1 = digits1[0];
//                    System.out.printf("El código ASCII para el carácter "+digits1[0]+" es %d.", codigoASCII1);  
//                    float a1=codigoASCII1;
//                    int b1;
//                    b1=(int)a1;
//                    System.out.println("\n");
//                    System.out.println("El ascii de "+digits1[0]+" es "+ b1);
//                    
//                    int codigoASCII2 = digits1[1];
//                    System.out.printf("El código ASCII para el carácter "+digits1[1]+" es %d.", codigoASCII2);  
//                    float a2=codigoASCII2;
//                    int b2;
//                    b2=(int)a2;
//                    System.out.println("\n");
//                    System.out.println("El ascii de "+digits1[1]+" es "+ b2);                    
//                    
//                    int codigoASCII3 = digits1[2];
//                    System.out.printf("El código ASCII para el carácter "+digits1[2]+" es %d.", codigoASCII3);  
//                    float a3=codigoASCII3;
//                    int b3;
//                    b3=(int)a3;
//                    System.out.println("\n");
//                    System.out.println("El ascii de "+digits1[2]+" es "+ b3);                     
//                    
//                    int codigoASCII4 = digits1[3];
//                    System.out.printf("El código ASCII para el carácter "+digits1[3]+" es %d.", codigoASCII4);  
//                    float a4=codigoASCII4;
//                    int b4;
//                    b4=(int)a4;
//                    System.out.println("\n");
//                    System.out.println("El ascii de "+digits1[3]+" es "+ b4); 
//                    
//                    int slot = (b1+b2+b3+b4)%11;
//                    System.out.println("La clave "+clave2+" se guardara en la posicion "+slot);

    }        
}
