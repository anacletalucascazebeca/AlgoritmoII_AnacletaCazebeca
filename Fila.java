import java.util.ArrayList;
public class Fila {
    private  ArrayList<String> fila = new ArrayList<>();
    public  void  enqueue(String iten){
        fila.add(iten);
    }
    public String dequeue(){
     if (!fila.isEmpty()){
         return fila.remove(0);
     }
     return null;
    }
    public String front(){
        if (!fila.isEmpty()){
            return fila.get(0);
        }
        return null;
    }
    public boolean isEmpty(){
        return fila.isEmpty();
    }
    public static  void  main(String[] args){
        Fila fila1 = new Fila();
        fila1.enqueue("Linguagem");
        fila1.enqueue("Algoritmo");
        fila1.enqueue("Método");
        fila1.enqueue("Web");
        fila1.enqueue("Electronica");
        fila1.enqueue("Laboratório");
        System.out.println("Item remorivo: "+fila1.dequeue());
        System.out.println("Item da frente: "+fila1.front());
        System.out.println("Fila vázia: "+fila1.isEmpty());

    }
}

