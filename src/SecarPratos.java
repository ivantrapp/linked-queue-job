import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.IntStream;

public class SecarPratos implements Runnable{
    Queue<Pessoa> secadores = new ConcurrentLinkedQueue<>();
    Queue<Integer> escorregador;

    List<Integer> pratosSujos;
    public SecarPratos(List<Pessoa> trabalhadores, List<Integer> pratosSujos, Queue<Integer> escorregador){
        this.pratosSujos = pratosSujos;
        this.escorregador = escorregador;
        trabalhadores.forEach(trabalhador -> {
            if(trabalhador.getTipo() == Tipo.SECA) {
                secadores.add(trabalhador);
            }
        });
    }

    @Override
    public void run() {
        System.out.println("run secar");
        while(!pratosSujos.isEmpty()){
            if (temPratoParaSecar()) {
                secar();
            } else {
                esperar();
            }
        }
    }

    private void esperar(){
        try {
            Thread.sleep(1000);
        } catch (Exception e){

        }
    }
    private boolean temPratoParaSecar() {
        if(escorregador.isEmpty()){
            return false ;
        } else {
            return true;
        }
    }

    private void secar() {
        System.out.println("Secando" + pratosSujos.size());
        Integer prato = escorregador.remove();
        Pessoa secador = secadores.peek();
        secadores.remove(secador);

        secador.setTemItem(true);
        try {
            Thread.sleep(2000);
        } catch (Exception e){
            System.out.printf("sleep");
        }

        secador.setTemItem(false);

        secadores.add(secador);
    }
}
