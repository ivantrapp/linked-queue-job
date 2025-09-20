import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.IntStream;

public class Pessoa {
    private List<Integer> pratossujos = IntStream.rangeClosed(1, 100)
            .boxed()
            .toList();

    Queue<Integer> escorregador= new ConcurrentLinkedQueue<>();
    public Pessoa(Tipo tipo){
        this.tipo = tipo;
    }
    private Tipo tipo;

    public boolean isTemItem() {
        return temItem;
    }

    public void setTemItem(boolean temItem) {
        this.temItem = temItem;
    }

    private boolean temItem;

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
}
