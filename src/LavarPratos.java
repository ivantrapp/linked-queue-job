import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.IntStream;

public class LavarPratos implements Runnable{

    private List<Pessoa> trabalhadores;

    private List<Integer> pratossujos;
    private Queue<Integer> escorregador;
    Queue<Pessoa> lavadores = new ConcurrentLinkedQueue<>();
    public LavarPratos(List<Pessoa> trabalhadores, Queue<Integer> escorregador, List<Integer> pratossujos){
        this.pratossujos = pratossujos;
        this.trabalhadores = trabalhadores;
        this.escorregador = escorregador;
        trabalhadores.forEach(trabalhador -> {
            if(trabalhador.getTipo() == Tipo.LAVA) {
                lavadores.add(trabalhador);
            }
        });
    }

    @Override
    public void run() {
        while(!pratossujos.isEmpty()){
            if(escorregador.size() < 10){
                System.out.println("Lavando" + pratossujos.size());
                Integer prato =pratossujos.removeFirst();
                Pessoa lavadorDisponivel = lavadores.peek();
                lavadores.remove(lavadorDisponivel);

                lavadorDisponivel.setTemItem(true);
                try {
                    Thread.sleep(1000);
                } catch (Exception e){
                    System.out.printf("sleep");
                }

                escorregador.add(prato);
                lavadorDisponivel.setTemItem(false);

                lavadores.add(lavadorDisponivel);
            }
        }
    }
}
