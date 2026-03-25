
import java.util.ArrayList;
public class Pilha {
    private ArrayList<String> pilha = new ArrayList<>();
    public  void  push(String item){
        pilha.add(item);
    }
    public String pop(){
        if (!pilha.isEmpty()){
            return pilha.remove(pilha.size()-1);
        }
        return null;
    }
    public String peek (){
        if (!pilha.isEmpty()){
            return pilha.get(pilha.size()-1);
        }
        return null;
    }
    public boolean isEmpty(){
        return pilha.isEmpty();
    }
    public static  void  main(String[] args){
        Pilha pilha = new Pilha ();
        pilha.push("20");
        pilha.push("22");
        pilha.push("24");
        pilha.push("26");

        System.out.println("ver o topo: "+pilha.peek());
        System.out.println("Item removido: "+pilha.pop());
        System.out.println("Pilha vázia: "+pilha.isEmpty());

    }
}

