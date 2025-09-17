package view;

import java.util.concurrent.Semaphore;
import controller.Thread01;
        
public class Thread01_View {
   
    public static void main (String [] args){
        
        Semaphore semaforo = new Semaphore(1);
        for (int carro = 1; carro <= 4; carro++){
            Thread01 t = new Thread01(semaforo);
            t.start();
        }
    
    }
    
}
