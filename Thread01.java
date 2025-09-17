package controller;

import java.util.concurrent.Semaphore;

public class Thread01 extends Thread {
    
    private int id = (int) threadId();
    private static int i = 0;
    private Semaphore semaforo = new Semaphore(1);
    private static String sentido[] = {"norte", "oeste", "sul", "leste"};
    
    public Thread01(Semaphore semaforo){
        this.semaforo = semaforo;
    }
    
    public void run(){
        try {
            semaforo.acquire();
            System.out.println("Carro " +id+ " esta cruzando o sentido " +sentido[i]);
            sleep(1000);
            i++;
        } catch (Exception e){
            e.printStackTrace();
        } finally {
            semaforo.release();
        }
    }
}

  


