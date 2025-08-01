/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mnlistadecanciones;
import java.util.ArrayList;
import javax.swing.JOptionPane;
public class ListadeCanciones {
   
   ArrayList<Cancion> listadecanciones = new ArrayList();
   
   public String Input(String text){
      return JOptionPane.showInputDialog(text) ;
   } 
   
   public void addCANCION(){
     String nombre = Input("nombre de la cancion ");
     String autor = Input ("autor");
     Cancion cancion = new Cancion();
     
     cancion.setNombre(nombre);
     cancion.setAutor(autor);
     listadecanciones.add(cancion);
       
   }
   
   public void getCANCIONES(){
      String string="";
      for(int i=0; i<listadecanciones.size();i++){
         string+=" CANCION " + (i + 1)+"\n"; 
         string+=" nombre: "+listadecanciones.get(i).getNombre()+"\n";
         string+=" autor: "+listadecanciones.get(i).getAutor()+"\n";
         
       }
      JOptionPane.showMessageDialog(null, string);
      
   }
   public void borrar_lista_de_canciones(){
       listadecanciones.clone();
   }
}
