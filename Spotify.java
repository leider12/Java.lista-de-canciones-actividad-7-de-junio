/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mplistadecanciones;
import javax.swing.JOptionPane;
import mnlistadecanciones.ListadeCanciones;
import mnlistadecanciones.Cancion;
public class Spotify {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ListadeCanciones obj = new ListadeCanciones();
        byte opcion;
        
        do{
            opcion = Byte.parseByte(JOptionPane.showInputDialog(
                    "menu principal\n"
                    + "1. agregar cancion\n"
                    + "2. lista de canciones\n"
                    + "3. buscar cancion\n"
                    + "4. salir "));
                
        switch (opcion){
            case 1:
                obj.addCANCION();
               break; 
            
            case 2:
               obj.getCANCIONES();
               break;
               
            case 3:
               obj.borrar_lista_de_canciones();
               break;
               
            case 4:
               JOptionPane.showMessageDialog(null,"good bye");
                break;
            default:
               JOptionPane.showMessageDialog(null,"not foun"); 
               break;
        }
         
     }while(opcion!=4);
    }
    
}
        
     
   
