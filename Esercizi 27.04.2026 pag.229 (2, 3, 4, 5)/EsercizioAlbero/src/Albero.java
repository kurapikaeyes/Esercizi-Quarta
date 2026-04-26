import java.util.LinkedList;

class Nodo{
    int info;
    LinkedList<Nodo> figli;

    public Nodo(int info){
        this.info = info;
        figli = new LinkedList<>();
    }
}

public class Albero {
    private int n_items;
    private Nodo root;

    public Albero(int n) {
        this.root = new Nodo(n);
        this.n_items = 1;
    }

    public Albero(){
        this.root = null;
        this.n_items = 0;
    }

    private Nodo cercaNodo(Nodo attuale, int cercato){
        if(attuale.info == cercato){
            return attuale;
        }
        for (Nodo n : attuale.figli){
            Nodo temp = cercaNodo(n, cercato);
            if (temp != null){
                return temp;
            }
        }
        return null;
    }

    /*public boolean add(int dove, int n){
        Nodo temp = cercaNodo(root, dove);
        if (temp != null){
            temp.figli.add(new Nodo(n));
            n_items++;
            return true;
        }
        return false;
    }*/

    private int size(Nodo attuale){ //es 2
        int cont = 1;
        for (Nodo n : attuale.figli ) {
            cont += size(n);
        }
        return cont;
    }

    public int size(){ //es 2
        if(root!=null){
            return size(root);
        }
        return 0;
    }

    private int massimo(Nodo attuale){ //es3
        int max = attuale.info;
        for (Nodo n : attuale.figli ) {
            int temp = massimo(n);
            if(temp > max){
                max = temp;
            }
        }
        return max;
    }

    public int massimo(){ //es 3
        if(root!=null){
            return massimo(root);
        }
        return -1;
    }

    private int profondita(Nodo attuale, int cercato, int lvl){ //es 4
        if(attuale.info == cercato){
            return lvl;
        }
        for (Nodo n : attuale.figli){
            int temp = profondita(n, cercato, lvl+1);
            if(temp != -1) return temp;
        }
        return -1;
    }

    public int profondita(int cercato){ //es 4
        if(root != null){
            return profondita(root, cercato, 0);
        }
        return -1;
    }

    public boolean add(int dove, int n){ //es 5
        Nodo temp = cercaNodo(root, dove);
        if (temp != null){
            if(cercaNodo(root, n) != null){
                return false;
            }
            temp.figli.add(new Nodo(n));
            n_items++;
            return true;
        }
        return false;
    }
}
