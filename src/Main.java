import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Integer> pratossujos = IntStream.rangeClosed(1, 100)
                .boxed().collect(Collectors.toList());
        Pessoa lava= new Pessoa(Tipo.LAVA);
        Pessoa seca1= new Pessoa(Tipo.SECA);
        Pessoa seca2= new Pessoa(Tipo.SECA);
        List<Pessoa> trabalhadores = new ArrayList<>();
        trabalhadores.add(lava);
        trabalhadores.add(seca1);
        trabalhadores.add(seca2);
        Queue<Integer> escorregador= new ConcurrentLinkedQueue<>();

        LavarPratos lavarPratos = new LavarPratos(trabalhadores, escorregador, pratossujos);
        SecarPratos secarPratos = new SecarPratos(trabalhadores, pratossujos, escorregador);

        Thread lavathread = new Thread(lavarPratos::run);

        Thread secathread = new Thread(secarPratos::run);
        lavathread.start();
        secathread.start();


    }
}