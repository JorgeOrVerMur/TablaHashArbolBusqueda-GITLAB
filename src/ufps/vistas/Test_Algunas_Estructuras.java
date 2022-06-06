/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ufps.vistas;
import java.util.Iterator;
import java.util.Scanner;
import ufps.util.colecciones_seed.*;
import ufps.util.varios.graficador.BTreePrinter;


/**
 *
 * @author MADARME
 */
public class Test_Algunas_Estructuras {
    
    public static void main(String args[])
    {
    crear_ListaSimple();
    crear_ListaDoble();
    crear_Pila();
    crear_ArbolBinarioBusqueda();
    //crear_TablaHash();
        System.out.println("\n");
    crear_TablaHashAB();
    
    }
    private static void crear_ListaSimple()
    {
        ListaS<Integer> l=new ListaS<>();
        for(int i=0;i<10;i++)
        {
            l.insertarAlInicio(i);
        }
        System.out.println("Esto es una lista simple:"+l.toString()+"null");
        System.out.println("Lista Simple-Usando Iteradores para su recorrido:");
        //"Lista Simple-Usando Iteradores para su recorrido:"
        for(int dato:l)
        {
            System.out.print(dato+"->");
        }
        
        System.out.println(l.get(100));
        
        //
    }
    
    
    
    private static void crear_ListaDoble()
    {
        ListaD<Integer> l=new ListaD<>();
        for(int i=0;i<10;i++)
        {
            l.insertarAlInicio(i);
        }
        System.out.println("Esto es una lista doble:"+l.toString()+"null");
        System.out.println(l.get(5));
        l.set(0,4);
        System.out.println("Esto es una lista doble:"+l.toString()+"null");
    }
    
    private static void crear_Pila()
    {
        Pila<Integer> l=new Pila<>();
        for(int i=0;i<10;i++)
        {
            l.apilar(i);
        }
        System.out.println("Esto es una pila:");
        while(!l.esVacia())
             System.out.print(l.desapilar()+"\t");
        System.out.println("");
    }
    
    
     private static void crear_ArbolBinarioBusqueda()
    {
        ArbolBinarioBusqueda<Integer> t=new ArbolBinarioBusqueda<>();
        for(int i=0;i<10;i++)
        {
            int algun_numero=(int)(Math.random()*100)+1;
            t.insertar(algun_numero);
        }
        System.out.println("Esto es un árbol Binario de Búsqueda con su Recorrido Inorden:");
        Iterator<Integer> it=t.inOrden();
        while(it.hasNext())
        {
            System.out.print(it.next()+"\t");
        }
        System.out.println("\n");
        System.out.println("El árbol inOrden:"+t.inOrden_Iterativo());
        System.out.println("\n");
        
        t.imprimeABB(t.getRaiz());
        
        BTreePrinter.printNode(t.getRaiz());
        
        //System.out.println("El árbol inOrden:"+t.inOrden());
    }
    
     /*
    private static void crear_TablaHash()
    {
        Scanner lectura = new Scanner (System.in);
        
        TablaHash<Integer, Integer> l=new TablaHash<>();
        for(int i=0;i<15;i++)
        {
            int algun_numero=(int)(Math.random()*100)+1;
            int numero = algun_numero%11;
            int algun_numero2=(int)(Math.random()*100)+1;
            
            //System.out.println("Ingrese su nombre: ");
            //String algun_numero2 = lectura.next();
            
            //String algun_numero= "a";
            //int algun_numero= 5;
            System.out.println("random es: "+algun_numero+ " su modulo es: "+numero+ " la iteracion es: "+i+" contiene al objeto: "+ algun_numero2);
            //l.insertar(numero, algun_numero);
            l.insertar(algun_numero, algun_numero2);
            //l.insertar(i, algun_numero2);
            //l.insertar(i, algun_numero);
        }
        System.out.println("Esto es una tabla Hash:"+"\n"+l.imprimir()+"null");
        //System.out.println(l.get(100));
        //l.set(100,4);
    }     
     */
     

    /*
   
     */    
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

            System.out.println("obtiene clave 2 " + tabla.getObjeto(clave2).toString());
            
            
            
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
    /*
    public static void crear_TablaHashAB() {
        Scanner lectura = new Scanner (System.in);
        ArbolBinarioBusqueda<Integer> arbol = new ArbolBinarioBusqueda();
        TablaHash_AB tabla = new TablaHash_AB();
        
        for(int i=0;i<7;i++)
        {
            int algun_numero=(int)(Math.random()*100)+1;
            //int numero = algun_numero%11;
            //int algun_numero2=(int)(Math.random()*100)+1;
            
            System.out.println("Ingrese su nombre: ");
            String clave = lectura.next();
            arbol.insertar(algun_numero);
            tabla.insertar(clave, algun_numero);
                        
        }        


            System.out.println(""+tabla.imprimir());
            
            System.out.println("Eliminar la Clave: ");
            int clave2 = lectura.nextInt();
            //int clave3 =  clave2;
            tabla.eliminar(clave2);

            System.out.println("borra clave: "+clave2);
            System.out.println(""+tabla.imprimir());


            System.out.println("Buscar la Clave: ");
            int clave3 = lectura.nextInt();
            System.out.println("obtiene clave: "+clave3 + " contiene el objeto "+tabla.getObjeto(clave3).toString());
    }         
    */

    
}
